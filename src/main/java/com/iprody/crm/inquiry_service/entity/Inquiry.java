package com.iprody.crm.inquiry_service.entity;

import com.iprody.crm.inquiry_service.enums.Source;
import com.iprody.crm.inquiry_service.enums.Status;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Base Entity for Inquiry.
 */
@Table("inquiry")
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Inquiry {

    @Id
    @Column("guid")
    private UUID guid;
    @Column("productrefid")
    private UUID productRefId;
    @Column("customerrefid")
    private UUID customerRefId;
    @Column("managerrefid")
    private UUID managerRefId;
    @Column("source")
    private Source source;
    @Column("comment")
    private String comment;
    @Column("status")
    private Status status;
    @Column("note")
    private String note;
    @Column("created_at")
    private LocalDateTime createdAt;
    @Column("updated_at")
    private LocalDateTime updatedAt;
    @Column("customer")
    private String customer;
    @Column("email")
    private String receiptEmail;

}
