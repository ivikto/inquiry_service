package com.iprody.crm.inquiry_service.service.impl;

import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.dto.PaymentStatusInfoDto;
import com.iprody.crm.inquiry_service.entity.Inquiry;
import com.iprody.crm.inquiry_service.exception.InquiryCreateException;
import com.iprody.crm.inquiry_service.exception.InquiryNotFoundException;
import com.iprody.crm.inquiry_service.exception.InquiryUpdateException;
import com.iprody.crm.inquiry_service.mapper.InquiryMapper;
import com.iprody.crm.inquiry_service.repo.InquiryRepository;
import com.iprody.crm.inquiry_service.service.PaymentSendService;
import com.iprody.crm.inquiry_service.service.InquiryService;
import com.iprody.crm.inquiry_service.util.InquiryBuilder;
import com.iprody.crm.inquiry_service.util.QueryBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Реализация интерфейса InquiryService, предоставляющего операции для управления запросами (Inquiry).
 * Этот сервис обрабатывает создание, обновление, получение и поиск запросов на основе различных критериев.
 * Работа с базой данных осуществляется через репозиторий InquiryRepository и
 * R2dbcEntityTemplate для продвинутых запросов.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class InquiryServiceImpl implements InquiryService {

    private final InquiryRepository inquiryRepository;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final InquiryMapper inquiryMapper;
    private final PaymentSendService paymentSendService;

    /**
     * Создает новый запрос (Inquiry) и отправляет его для оплаты в Payment Service
     * @param dto объект InquiryDto, содержащий данные нового запроса.
     * @return Mono с созданным объектом InquiryDto.
     */
    @Override
    public Mono<InquiryDto> createInquiry(InquiryCreateDto dto) {
        return inquiryRepository.save(InquiryBuilder.buildInquiry(dto))
                .flatMap(entity -> {
                    InquiryDto inquiryDto = inquiryMapper.inquiryToInquiryDto(entity);
                    return paymentSendService.sendInquiryToPaymentService(inquiryDto)
                            .thenReturn(inquiryDto);
                })
                .onErrorMap(ex -> {
                    log.error("Ошибка при создании Inquiry", ex);
                    return new InquiryCreateException("Ошибка при создании Inquiry");
                });
    }

    /**
     * Обновляет существующий запрос (Inquiry) по GUID.
     * @param guid уникальный идентификатор запроса.
     * @param dto объект InquiryUpdateDto с обновляемыми данными.
     * @return Mono с обновленным запросом InquiryDto.
     */
    @Override
    public Mono<InquiryDto> updateInquiry(UUID guid, InquiryUpdateDto dto) {
        return inquiryRepository.getInquiriesByGuid(guid)
                .switchIfEmpty(Mono.error(new InquiryNotFoundException("Запись с GUID не найдена")))
                .onErrorMap(ex -> {
                    log.error("Ошибка при поиске Inquiry для обновления", ex);
                    return new InquiryNotFoundException("Не найден Inquiry для обновления");
                })
                .flatMap(inquiry -> {
                    inquiryMapper.updateInquiryFromDto(dto, inquiry);
                    inquiry.setUpdatedAt(LocalDateTime.now());
                    return inquiryRepository.save(inquiry)
                            .map(inquiryMapper::inquiryToInquiryDto)
                            .onErrorMap(ex -> {
                                log.error("Ошибка при обновлении Inquiry", ex);
                                return new InquiryUpdateException("Ошибка при обновлении Inquiry");
                            });
                });
    }

    /**
     * Обновляет существующий запрос (Inquiry) по GUID из PaymentStatusInfoDto.
     * @param dto объект PaymentStatusInfoDto с обновляемыми данными.
     * @return Mono<Void>.
     */
    @Override
    public Mono<Void> updateInquiry(PaymentStatusInfoDto dto) {
        return inquiryRepository.getInquiriesByGuid(dto.getGuid())
                .flatMap(inquiry -> {
                    inquiry.setUpdatedAt(LocalDateTime.now());
                    inquiry.setStatus(dto.getStatus());
                    return inquiryRepository.save(inquiry)
                            .onErrorMap(ex -> {
                                log.error("Ошибка при обновлении Inquiry", ex);
                                return new InquiryUpdateException("Ошибка при обновлении Inquiry");
                            });
                })
                .switchIfEmpty(Mono.defer(() -> {
                    String message = "Запись с GUID " + dto.getGuid() + " не найдена";
                    log.warn(message);
                    return Mono.error(new InquiryNotFoundException(message));
                }))
                .onErrorResume(ex -> {
                    log.error("Общая ошибка при обновлении Inquiry", ex);
                    return Mono.error(ex);
                })
                .then();
    }

    /**
     * Получает запрос (Inquiry) по GUID.
     * @param guid уникальный идентификатор запроса.
     * @return Mono с найденным запросом InquiryDto или пустое значение, если запрос не найден.
     */
    @Override
    public Mono<InquiryDto> getInquiryByGuid(UUID guid) {
        return inquiryRepository.getInquiriesByGuid(guid)
                .switchIfEmpty(Mono.error(new InquiryNotFoundException("Запись с GUID не найдена")))
                .map(inquiryMapper::inquiryToInquiryDto)
                .onErrorMap(ex -> {
                    log.error("Ошибка при поиске Inquiry по guid", ex);
                    return new InquiryNotFoundException("Ошибка при поиске Inquiry по guid");
                });
    }

    /**
     * Выполняет поиск запросов (Inquiry) на основе переданных критериев.
     *
     * @param pageable объект Pageable для пагинации результатов.
     * @param customerRefId идентификатор клиента, по которому фильтруются запросы (null, если не применяется).
     * @param managerRefId идентификатор менеджера, по которому фильтруются запросы (null, если не применяется).
     * @param productRefId идентификатор продукта, по которому фильтруются запросы (null, если не применяется).
     * @param status статус запроса, по которому фильтруются результаты (null, если не применяется).
     * @return Flux, содержащий список подходящих запросов InquiryDto.
     */
    @Override
    public Flux<InquiryDto> searchInquiry(Pageable pageable, UUID customerRefId, UUID managerRefId, UUID productRefId, String status) {
        Query query = QueryBuilder.build(pageable, customerRefId, managerRefId, productRefId, status);

        return r2dbcEntityTemplate.select(query, Inquiry.class)
                .map(inquiryMapper::inquiryToInquiryDto)
                .onErrorMap(ex -> {
                    log.error("Ошибка при поиске Inquiry по criteria", ex);
                    return new InquiryNotFoundException("Ошибка при поиске Inquiry по criteria");
                });
    }

}