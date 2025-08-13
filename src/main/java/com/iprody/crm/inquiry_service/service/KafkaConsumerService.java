package com.iprody.crm.inquiry_service.service;

import com.iprody.crm.inquiry_service.dto.PaymentStatusInfoDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final InquiryService inquiryService;

    @KafkaListener(topics = "payment-inquiry-topic")
    public void listen(@Payload PaymentStatusInfoDto dto) {

        log.info("Сообщение из Kafka: {}", dto);

        inquiryService.updateInquiry(dto)
                .doOnSuccess(v -> log.info("Inquiry успешно обновлён: {}", dto.getGuid()))
                .doOnError(e -> log.error("Ошибка при обновлении Inquiry: {}", e.getMessage(), e))
                .subscribe();

    }
}

