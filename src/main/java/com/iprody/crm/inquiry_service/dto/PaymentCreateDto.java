package com.iprody.crm.inquiry_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
@Data
public class PaymentCreateDto {
    @Schema(
            description = "Inquiry guid",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID inquiryRefId;
    @Schema(
            description = "Product price",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "100.5"
    )
    private BigDecimal amount;
    @Schema(
            description = "Price currency",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "RUB"
    )
    private String currency;

    @Schema(
            description = "Place by manager where take in work",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Manager note"
    )
    private String note;

    @Size(max = 50, message = "Customer must not exceed 50 characters")
    @Schema(
            description = "Place customer name",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Customer name"
    )
    private String customer;
    @Size(max = 100, message = "Email must not exceed 100 characters")
    @Schema(
            description = "Place email address",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Email address"
    )
    private String receiptEmail;
}
