package com.iprody.crm.inquiry_service;

import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.entity.Inquiry;
import com.iprody.crm.inquiry_service.enums.Manager;
import com.iprody.crm.inquiry_service.enums.Source;
import com.iprody.crm.inquiry_service.enums.Status;
import com.iprody.crm.inquiry_service.util.ParseSortString;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.UUID;

public class TestUtil {

    public static InquiryCreateDto getInquiryCreateDto() {
        return InquiryCreateDto.builder()
                .customerRefId(UUID.randomUUID())
                .productRefId(UUID.randomUUID())
                .source(Source.CRM)
                .comment("Test Comment")
                .build();
    }

    public static Inquiry getInquiry() {
        return Inquiry.builder()
                .productRefId(UUID.randomUUID())
                .customerRefId(UUID.randomUUID())
                .source(Source.CRM)
                .comment("Test Comment" + (int) (Math.random() * 100))
                .status(Status.NEW)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .managerRefId(Manager.HEAD_MANAGER.getValue())
                .build();
    }


    public static InquiryDto getInquiryDto() {
        return InquiryDto.builder()
                .productRefId(UUID.randomUUID())
                .customerRefId(UUID.randomUUID())
                .source(Source.CRM)
                .comment("Test Comment")
                .status(Status.NEW)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .managerRefId(Manager.HEAD_MANAGER.getValue())
                .build();
    }

    public static InquiryUpdateDto getInquiryUpdateDto() {
        return InquiryUpdateDto.builder()
                .productRefId(UUID.randomUUID())
                .managerRefId(UUID.randomUUID())
                .comment("Test comment")
                .note("Test note")
                .status(Status.NEW)
                .build();
    }

    public static Pageable getPageable() {
        return PageRequest.of(1, 10, ParseSortString.parseSort("created_at: DESC"));
    }
}
