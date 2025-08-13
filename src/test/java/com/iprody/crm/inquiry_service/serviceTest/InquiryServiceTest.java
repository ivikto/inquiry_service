package com.iprody.crm.inquiry_service.serviceTest;

import com.iprody.crm.inquiry_service.TestUtil;
import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.dto.InquiryDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.entity.Inquiry;
import com.iprody.crm.inquiry_service.enums.Status;
import com.iprody.crm.inquiry_service.exception.InquiryCreateException;
import com.iprody.crm.inquiry_service.exception.InquiryNotFoundException;
import com.iprody.crm.inquiry_service.exception.InquiryUpdateException;
import com.iprody.crm.inquiry_service.mapper.InquiryMapper;
import com.iprody.crm.inquiry_service.repo.InquiryRepository;
import com.iprody.crm.inquiry_service.service.impl.InquiryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Query;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit test class for the InquiryService implementation.
 */
@ExtendWith(MockitoExtension.class)
public class InquiryServiceTest {

    @Mock
    private InquiryRepository inquiryRepository;
    @Mock
    private R2dbcEntityTemplate r2dbcEntityTemplate;
    @Mock
    private InquiryMapper inquiryMapper;

    @InjectMocks
    private InquiryServiceImpl inquiryService;

    private InquiryCreateDto inquiryCreateDto;
    private Inquiry inquiry;
    private InquiryDto inquiryDto;
    private InquiryUpdateDto inquiryUpdateDto;
    private UUID uuid;

    @BeforeEach
    void initFields() {
        inquiryCreateDto = TestUtil.getInquiryCreateDto();
        inquiry = TestUtil.getInquiry();
        inquiryDto = TestUtil.getInquiryDto();
        inquiryUpdateDto = TestUtil.getInquiryUpdateDto();
        uuid = UUID.randomUUID();
    }


    @Test
    void createInquirySuccessfullyTest() {
        ArgumentCaptor<Inquiry> inquiryCaptor = ArgumentCaptor.forClass(Inquiry.class);
        when(inquiryRepository.save(any(Inquiry.class))).thenReturn(Mono.just(inquiry));
        when(inquiryMapper.inquiryToInquiryDto(any(Inquiry.class))).thenReturn(inquiryDto);

        StepVerifier.create(inquiryService.createInquiry(inquiryCreateDto))
                .expectNext(inquiryDto)
                .verifyComplete();

        verify(inquiryRepository).save(inquiryCaptor.capture());
        Inquiry savedInquiry = inquiryCaptor.getValue();
        assertEquals("CRM", savedInquiry.getSource().name());
        assertEquals("Test Comment", savedInquiry.getComment());
    }

    /**
     * Tests the unsuccessful creation of an Inquiry by verifying that an InquiryCreateException
     */
    @Test
    void createInquiryUnSuccessfullyTest() {
        when(inquiryRepository.save(any(Inquiry.class))).thenReturn(Mono.error(new InquiryCreateException("Ошибка")));

        StepVerifier.create(inquiryService.createInquiry(inquiryCreateDto))
                .expectError(InquiryCreateException.class)
                .verify();
    }

    /**
     * Tests the successful update of an Inquiry entity.
     */
    @Test
    void updateInquirySuccessfullyTest() {
        when(inquiryRepository.getInquiriesByGuid(uuid)).thenReturn(Mono.just(inquiry));
        doAnswer(invocation -> {
            InquiryUpdateDto src = invocation.getArgument(0);
            Inquiry target = invocation.getArgument(1);
            target.setComment(src.getComment());
            return null;
        }).when(inquiryMapper).updateInquiryFromDto(inquiryUpdateDto, inquiry);

        when(inquiryRepository.save(inquiry)).thenReturn(Mono.just(inquiry));

        when(inquiryMapper.inquiryToInquiryDto(inquiry)).thenReturn(inquiryDto);

        StepVerifier.create(inquiryService.updateInquiry(uuid, inquiryUpdateDto))
                .expectNext(inquiryDto)
                .verifyComplete();
    }

    /**
     * Tests the unsuccessful update of an inquiry when the inquiry cannot be found.
     */
    @Test
    void updateInquiryUnSuccessfullyOneTest() {
        when(inquiryRepository.getInquiriesByGuid(uuid)).thenReturn(Mono.error(new InquiryNotFoundException("Not Found")));

        StepVerifier.create(inquiryService.updateInquiry(uuid, inquiryUpdateDto))
                .expectError(InquiryNotFoundException.class)
                .verify();
    }

    /**
     * This method tests the scenario where updating an inquiry fails due to an exception
     * thrown during the `save` operation in the `InquiryRepository`.
     */
    @Test
    void updateInquiryUnSuccessfullyTwoTest() {
        when(inquiryRepository.getInquiriesByGuid(uuid)).thenReturn(Mono.just(inquiry));
        doAnswer(invocation -> {
            InquiryUpdateDto src = invocation.getArgument(0);
            Inquiry target = invocation.getArgument(1);
            target.setComment(src.getComment());
            return null;
        }).when(inquiryMapper).updateInquiryFromDto(inquiryUpdateDto, inquiry);

        when(inquiryRepository.save(inquiry)).thenReturn(Mono.error(new InquiryUpdateException("Update Exception")));

        StepVerifier.create(inquiryService.updateInquiry(uuid, inquiryUpdateDto))
                .expectError(InquiryUpdateException.class)
                .verify();
    }

    /**
     * Tests the successful retrieval of an Inquiry by its GUID and its mapping to an InquiryDto.
     */
    @Test
    void getInquiryByGuidSuccessfullyTest() {
        inquiryDto.setGuid(uuid);

        when(inquiryRepository.getInquiriesByGuid(uuid)).thenReturn(Mono.just(inquiry));
        when(inquiryMapper.inquiryToInquiryDto(inquiry)).thenReturn(inquiryDto);

        StepVerifier.create(inquiryService.getInquiryByGuid(uuid))
                .expectNext(inquiryDto)
                .verifyComplete();

        assertEquals(uuid, inquiryDto.getGuid());
    }

    /**
     * Tests the unsuccessful retrieval of an Inquiry by its GUID when the inquiry is not found.
     */
    @Test
    void getInquiryByGuidUnSuccessfullyTest() {
        when(inquiryRepository.getInquiriesByGuid(uuid)).thenReturn(Mono.error(new InquiryNotFoundException("Not found")));

        StepVerifier.create(inquiryService.getInquiryByGuid(uuid))
                .expectError(InquiryNotFoundException.class)
                .verify();
    }

    /**
     * Tests the successful execution of the search functionality for inquiries.
     */
    @Test
    void searchInquirySuccessfullyTest() {
        Inquiry inquiry1 = new Inquiry();
        Inquiry inquiry2 = new Inquiry();
        Inquiry inquiry3 = new Inquiry();
        Inquiry[] list = { inquiry1, inquiry2, inquiry3};
        for (Inquiry inc : list) {
            inc.setGuid(UUID.randomUUID());
            inc.setStatus(Status.NEW);
        }

        when(r2dbcEntityTemplate.select(any(Query.class), eq(Inquiry.class))).thenReturn(Flux.just(inquiry1, inquiry2, inquiry3));

        when(inquiryMapper.inquiryToInquiryDto(inquiry1)).thenReturn(inquiryDto);
        when(inquiryMapper.inquiryToInquiryDto(inquiry2)).thenReturn(inquiryDto);
        when(inquiryMapper.inquiryToInquiryDto(inquiry3)).thenReturn(inquiryDto);

        StepVerifier.create(inquiryService.searchInquiry(TestUtil.getPageable(), null, null, null, Status.NEW.toString()))
                .expectNext(
                        inquiryMapper.inquiryToInquiryDto(inquiry1),
                        inquiryMapper.inquiryToInquiryDto(inquiry2),
                        inquiryMapper.inquiryToInquiryDto(inquiry3))
                .verifyComplete();
    }

    /**
     * Tests the unsuccessful search of inquiries based on given criteria.
     */
    @Test
    void searchInquiryUnSuccessfullyTest() {
        when(r2dbcEntityTemplate.select(any(Query.class), eq(Inquiry.class))).thenReturn(Flux.error(new InquiryNotFoundException("Not Found")));

        StepVerifier.create(inquiryService.searchInquiry(TestUtil.getPageable(), null, null, null, Status.NEW.toString()))
                .expectError(InquiryNotFoundException.class)
                .verify();
    }
}
