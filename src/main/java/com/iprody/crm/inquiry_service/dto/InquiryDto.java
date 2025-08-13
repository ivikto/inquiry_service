package com.iprody.crm.inquiry_service.dto;

import com.iprody.crm.inquiry_service.enums.Source;
import com.iprody.crm.inquiry_service.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Data Transfer Object (DTO) representing an inquiry.
 * This class serves as a DTO for transferring data related to inquiries within the system.
 * It encapsulates details about the inquiry, including its unique identifier, associated references,
 * source, comment, status, and timestamps for creation and update events.
 * Fields:
 * - guid: Unique identifier for the inquiry.
 * - productRefId: Identifier for the associated product.
 * - customerRefId: Identifier for the associated customer.
 * - managerRefId: Identifier for the associated manager.
 * - source: Origin or source of the inquiry.
 * - comment: General comment or description of the inquiry.
 * - status: Current status of the inquiry.
 * - note: Additional note or remark related to the inquiry.
 * - createdAt: Timestamp indicating when the inquiry was created.
 * - updatedAt: Timestamp indicating the last update to the inquiry.
 */
@Data
@Builder
public class InquiryDto {

    @Schema(
            description = " Inquiry guid",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID guid;
    @Schema(
            description = "Reference to product",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID productRefId;
    @Schema(
            description = "Reference to customer",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID customerRefId;
    @Schema(
            description = "Reference to manager",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID managerRefId;
    @Schema(
            description = "Source of inquiry",
            requiredMode = Schema.RequiredMode.REQUIRED,
            example = "Landing_Page, CRM, Telegram"
    )
    private Source source;
    @Size(max = 500, message = "comment must not exceed 500 characters")
    @Schema(
            description = "Place where an inquiry was initiated and propagated to the service",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Just a comment"
    )
    private String comment;
    @Schema(
            description = "Status of Inquiry",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "NEW, IN_PROGRESS, PAYMENT, PAID, REJECTED"
    )
    private Status status;
    @Schema(
            description = "Place by manager where take in work",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Manager note"
    )
    private String note;
    @Schema(
            description = "Inquiry create date",
            example = "2025-05-05T00:00:00Z"
    )
    private LocalDateTime createdAt;
    @Schema(
            description = "Inquiry update date",
            example = "2025-05-05T00:00:00Z"
    )
    private LocalDateTime updatedAt;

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
