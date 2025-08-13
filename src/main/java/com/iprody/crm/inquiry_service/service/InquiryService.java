package com.iprody.crm.inquiry_service.service;

import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.dto.PaymentStatusInfoDto;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface InquiryService {

    /**
     * Create Inquiry.
     */
    Mono<InquiryDto> createInquiry(InquiryCreateDto dto);

    /**
     * Update Inquiry.
     */
    Mono<InquiryDto> updateInquiry(UUID guid, InquiryUpdateDto dto);

    /**
     * Update Inquiry status from kafka message.
     */
    Mono<Void> updateInquiry(PaymentStatusInfoDto dto);

    /**
     * Search Inquiry by guid.
     */
    Mono<InquiryDto> getInquiryByGuid(UUID guid);

    /**
     * Search Inquiry by criteria with filter.
     */
    Flux<InquiryDto> searchInquiry(Pageable pageable, UUID customerRefId, UUID managerRefId, UUID productRefId, String status);



}
