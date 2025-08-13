package com.iprody.crm.inquiry_service.service;

import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.PaymentCreateDto;
import com.iprody.crm.inquiry_service.enums.Status;
import com.iprody.crm.inquiry_service.repo.InquiryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentSendService {

    private final WebClient.Builder webClientBuilder;
    private final ProductGetService productGetService;
    private final InquiryRepository inquiryRepository;

    private static final int MAX_RETRIES = 5;
    private static final long RETRY_INTERVAL = 1;
    @Value("${payment.send-url}")
    private String PAYMENT_SERVICE_URL;

    /**
     * Sends an inquiry to the payment service for processing.
     * Converts the {@link InquiryDto} into a {@link PaymentCreateDto}, sends it to the payment service,
     * and updates the status of the inquiry accordingly.
     * Logs the process and handles errors by updating the inquiry's status as "REJECTED".
     * @param dto the {@link InquiryDto} containing inquiry details to be processed by the payment service.
     * @return a {@link Mono} that completes when the operation is finished.
     */
    public Mono<Void> sendInquiryToPaymentService(InquiryDto dto) {
        return getPaymentCreateDto(dto)
                .flatMap(this::send)
                .flatMap(response -> {
                    log.info("Inquiry переведен в статус PAYMENT: {}", dto.getGuid());
                    return updateInquiryStatus(dto, Status.PAYMENT);
                })
                .onErrorResume(ex -> {
                    log.error("Ошибка при обработке запроса в sendToPaymentService", ex);
                    return updateInquiryStatus(dto, Status.REJECTED);
                })
                .then(Mono.fromRunnable(() -> log.info("Завершена обработка запроса sendToPaymentService: {}", dto.getGuid())));
    }

    /**
     * Constructs a PaymentCreateDto object based on the provided InquiryDto.
     * The method fetches product information associated with the product reference ID in
     * the InquiryDto and maps it into a PaymentCreateDto with necessary fields populated.
     * @param dto the InquiryDto containing information such as the inquiry reference ID,
     *            product reference ID, note, customer, and receipt email.
     * @return a Mono containing the created PaymentCreateDto, built with the provided InquiryDto
     *         and fetched product information.
     */
    private Mono<PaymentCreateDto> getPaymentCreateDto(InquiryDto dto) {
        return productGetService.getProductInfo(dto.getProductRefId())
                .map(productInfoDto ->
                        PaymentCreateDto.builder()
                                .inquiryRefId(dto.getGuid())
                                .amount(productInfoDto.getPrice())
                                .currency(productInfoDto.getCurrency())
                                .note(dto.getNote())
                                .customer(dto.getCustomer())
                                .receiptEmail(dto.getReceiptEmail())
                                .build()
                );
    }

    /**
     * Updates the status of an inquiry based on the provided InquiryDto and Status.
     * @param dto    the InquiryDto containing the unique identifier (GUID) of the inquiry to update
     * @param status the new Status to be set for the inquiry
     * @return a Mono indicating the completion of the status update operation
     */
    private Mono<Void> updateInquiryStatus(InquiryDto dto, Status status) {
        return inquiryRepository.getInquiriesByGuid(dto.getGuid())
                .flatMap(element -> {
                    element.setStatus(status);
                    return inquiryRepository.save(element);
                }).then();
    }

    /**
     * Sends a payment creation request to the payment service.
     * Retries the request a fixed number of times in case of failure and throws an exception if the retry limit is exceeded.
     * @param paymentCreateDto the payment creation details to be sent to the payment service
     * @return a Mono emitting the response as a String from the payment service
     */
    private Mono<String> send(PaymentCreateDto paymentCreateDto) {
        return webClientBuilder.build()
                .post()
                .uri(PAYMENT_SERVICE_URL)
                .bodyValue(paymentCreateDto)
                .retrieve()
                .bodyToMono(String.class)
                .retryWhen(
                        Retry.fixedDelay(MAX_RETRIES, Duration.ofMinutes(RETRY_INTERVAL))
                                .doBeforeRetry(retrySignal ->
                                        log.warn("Попытка {} из {} для запроса create Payment",
                                                retrySignal.totalRetries() + 1, MAX_RETRIES))
                                .onRetryExhaustedThrow((spec, signal) ->
                                        new RuntimeException("Превышено максимальное количество попыток"))
                );
    }
}
