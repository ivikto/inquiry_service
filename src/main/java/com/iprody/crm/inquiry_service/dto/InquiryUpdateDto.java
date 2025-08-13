package com.iprody.crm.inquiry_service.dto;

import com.iprody.crm.inquiry_service.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

/**
 * Data Transfer Object (DTO) for updating an existing inquiry.*
 * This class represents the necessary data for updating an inquiry record within the system.
 * It encapsulates information such as references to associated entities, comments,
 * and the current status of the inquiry.
 * Fields:
 * - productRefId: Unique identifier for the associated product.
 * - managerRefId: Unique identifier for the assigned manager.
 * - comment: Additional remarks or details related to the inquiry update.
 * - status: The current operational status of the inquiry.
 */
@Data
@Builder
@Schema(description = "Inquiry update DTO")
public class InquiryUpdateDto {
    @Schema(
            description = "Reference to product",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID productRefId;
    @Schema(
            description = "Reference to manager",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            maxLength = 36,
            example = "8f6a068c-2393-427a-9297-0e5e79f07a7c"
    )
    private UUID managerRefId;
    @Size(max = 500, message = "comment must not exceed 500 characters")
    @Schema(
            description = "Place where an inquiry was initiated and propagated to the service",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Just a comment"
    )
    private String comment;
    @Size(max = 500, message = "note must not exceed 500 characters")
    @Schema(
            description = "Place by manager where take in work",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "Manager note"
    )
    private String note;
    @Schema(
            description = "Status of Inquiry",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED,
            example = "NEW, IN_PROGRESS, PAYMENT, PAID, REJECTED"
    )
    private Status status;

    public boolean isEmpty() {
        return productRefId == null &&
                managerRefId == null &&
                (comment == null || comment.isBlank()) &&
                (note == null || note.isBlank()) &&
                status == null;
    }
}
