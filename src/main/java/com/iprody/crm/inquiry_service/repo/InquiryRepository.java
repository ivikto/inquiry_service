package com.iprody.crm.inquiry_service.repo;

import com.iprody.crm.inquiry_service.entity.Inquiry;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;


/**
 * Inquiry repository.
 */
public interface InquiryRepository extends R2dbcRepository<Inquiry, UUID> {

    /**
     * Retrieves an Inquiry by its unique identifier (GUID).
     *
     * @param guid the unique identifier of the Inquiry to retrieve
     * @return a Mono emitting the Inquiry object if found, or empty if not present
     */
    Mono<Inquiry> getInquiriesByGuid(UUID guid);
}
