package com.iprody.crm.inquiry_service.dto;

import com.iprody.crm.inquiry_service.enums.Source;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

/**
 * Data Transfer Object (DTO) for creating a new Inquiry.
 * This DTO serves as a lightweight object for transferring data necessary
 * for creating a new inquiry within the system. It includes references
 * to the related product, customer, and manager, as well as additional
 * details about the inquiry, such as its source, comment, and note.
 * The fields in this DTO are:
 * - productRefId: Identifier for the associated product.
 * - customerRefId: Identifier for the associated customer.
 * - managerRefId: Identifier for the manager handling the inquiry.
 * - source: Origin or source from which the inquiry was initiated.
 * - comment: General comment or description related to the inquiry.
 * - note: Additional note or remark about the inquiry.
 */
@Data
@Schema(description = "Inquiry creation DTO")
@Builder
@AllArgsConstructor
public class InquiryCreateDto {

    @NotNull(message = "productRefId must not be null")
    @Schema(
            description = "Reference to product",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID productRefId;
    @NotNull(message = "customerRefId must not be null")
    @Schema(
            description = "Reference to customer",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID customerRefId;
    @Schema(
            description = "Source of inquiry",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "Landing_Page, CRM, Telegram"
    )
    @NotNull(message = "source must not be null")
    private Source source;
    @Size(max = 500, message = "comment must not exceed 500 characters")
    @Schema(
            description = "Place where an inquiry was initiated and propagated to the service",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Just a comment"
    )
    private String comment;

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
