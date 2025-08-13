package com.iprody.crm.inquiry_service.controllerTest;

import com.iprody.crm.inquiry_service.TestUtil;
import com.iprody.crm.inquiry_service.dto.InquiryCreateDto;
import com.iprody.crm.inquiry_service.dto.InquiryUpdateDto;
import com.iprody.crm.inquiry_service.entity.Inquiry;
import com.iprody.crm.inquiry_service.repo.InquiryRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ActiveProfiles("test")
public class InquiryControllerTest {

    @Autowired
    private WebTestClient webTestClient;
    @Autowired
    private InquiryRepository inquiryRepository;

    private static final String BASE_URL = "/api";
    private static final String GET_URL = BASE_URL + "/search/";
    private static final String CREATE_URL = BASE_URL + "/create";
    private static final String UPDATE_URL = BASE_URL + "/update/";

    private InquiryCreateDto inquiryCreateDto;
    private Inquiry inquiry;
    private Inquiry inquiry2;
    private InquiryUpdateDto inquiryUpdateDto;
    private UUID uuid;

    @BeforeEach
    void initFields() {
        inquiryCreateDto = TestUtil.getInquiryCreateDto();
        inquiry = TestUtil.getInquiry();
        inquiry2 = TestUtil.getInquiry();
        inquiryUpdateDto = TestUtil.getInquiryUpdateDto();
        uuid = UUID.randomUUID();

        inquiryRepository.save(inquiry).block();
        inquiryRepository.save(inquiry2).block();

    }

    @AfterEach
    void tearDown() {
        inquiryRepository.deleteById(inquiry.getGuid()).block();
        inquiryRepository.deleteById(inquiry2.getGuid()).block();
    }

    @Test
    void createSuccessfullyTest() {
        webTestClient.post()
                .uri(CREATE_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(inquiryCreateDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.productRefId").isEqualTo(inquiryCreateDto.getProductRefId())
                .jsonPath("$.customerRefId").isEqualTo(inquiryCreateDto.getCustomerRefId())
                .jsonPath("$.source").isEqualTo(inquiryCreateDto.getSource())
                .jsonPath("$.comment").isEqualTo(inquiryCreateDto.getComment());
    }

    @Test
    void createUnSuccessfullyTest() {
        String invalidJson = """
        {
          "customerRefId": "81f17ca8-2aae-4831-8241-8f2656c8d0fb",
          "source": "CRM",
          "comment": "asdasdasdasd"
        }
        """;

        webTestClient.post()
                .uri(CREATE_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(invalidJson)
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void updateSuccessfullyTest() {
        webTestClient.patch()
                .uri(UPDATE_URL + inquiry.getGuid())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(inquiryUpdateDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.productRefId").isEqualTo(inquiryUpdateDto.getProductRefId())
                .jsonPath("$.managerRefId").isEqualTo(inquiryUpdateDto.getManagerRefId())
                .jsonPath("$.comment").isEqualTo(inquiryUpdateDto.getComment())
                .jsonPath("$.note").isEqualTo(inquiryUpdateDto.getNote())
                .jsonPath("$.status").isEqualTo(inquiryUpdateDto.getStatus());
    }

    @Test
    void updateUnSuccessfullyTest() {
        String invalidJson = """
        {
          }
        """;

        System.out.println(inquiryUpdateDto);
        webTestClient.patch()
                .uri(UPDATE_URL + uuid)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(invalidJson)
                .exchange()
                .expectStatus().isNotFound();
    }


    @Test
    void getInquiryByGuid() {
        webTestClient.get()
                .uri(GET_URL + inquiry.getGuid())
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.productRefId").isEqualTo(inquiry.getProductRefId())
                .jsonPath("$.managerRefId").isEqualTo(inquiry.getManagerRefId())
                .jsonPath("$.comment").isEqualTo(inquiry.getComment())
                .jsonPath("$.note").isEqualTo(inquiry.getNote())
                .jsonPath("$.status").isEqualTo(inquiry.getStatus());
    }

    @Test
    void getInquiryByGuidUnSuccessfullyTest() {
        webTestClient.get()
                .uri(GET_URL + uuid)
                .exchange()
                .expectStatus().isNotFound();
    }


    @Test
    void searchInquiryByCriteriaSuccessfullyTest() {
        webTestClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path(GET_URL)
                                .queryParam("page", 0)
                                .queryParam("size", 2)
                                .queryParam("status", "NEW")
                                .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].status").isEqualTo(inquiry.getStatus())
                .jsonPath("$[1].status").isEqualTo(inquiry2.getStatus())
                .jsonPath("$[2].comment").doesNotExist();
    }


    @Test
    void searchInquiryByCriteriaUnSuccessfullyTest() {
        webTestClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path(GET_URL)
                                .queryParam("page", 0)
                                .queryParam("size", 2)
                                .queryParam("status", "ASD")
                                .build())
                .exchange()
                .expectStatus().isBadRequest();
    }
}
