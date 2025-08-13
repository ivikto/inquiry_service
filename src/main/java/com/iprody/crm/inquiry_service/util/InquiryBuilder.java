package com.iprody.crm.inquiry_service.util;

import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.entity.Inquiry;
import com.iprody.crm.inquiry_service.enums.Manager;
import com.iprody.crm.inquiry_service.enums.Status;

import java.time.LocalDateTime;

public class InquiryBuilder {

    /**
     * Builds an Inquiry object using the provided InquiryCreateDto data.
     *
     * @param dto the data transfer object containing the inquiry details such as
     *            product reference ID, customer reference ID, manager reference ID,
     *            source, comment, and note.
     * @return an Inquiry object populated with the data provided in the InquiryCreateDto,
     *         and default values for status, createdAt, and updatedAt fields.
     */
    public static Inquiry buildInquiry(InquiryCreateDto dto) {

        return setManager(Inquiry.builder()
                .productRefId(dto.getProductRefId())
                .customerRefId(dto.getCustomerRefId())
                .source(dto.getSource())
                .comment(dto.getComment())
                .status(Status.NEW)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .customer(dto.getCustomer())
                .receiptEmail(dto.getCustomer())
                .build());
    }

    private static Inquiry setManager(Inquiry inquiry) {
        inquiry.setManagerRefId(Manager.HEAD_MANAGER.getValue());
        return inquiry;
    }
}
