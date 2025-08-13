package com.iprody.crm.inquiry_service.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iprody.crm.inquiry_service.dto.ProductInfoDto;
import com.iprody.crm.inquiry_service.dto.TokenResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductGetService {

    private final WebClient.Builder webClientBuilder;
    private final ObjectMapper objectMapper;
    @Value("${keycloak.get-token-url}")
    private String KEYCLOAK_GET_TOKEN_URL;
    @Value("${product.get-product-url}")
    private String PRODUCT_GET_URL;

    /**
     * Retrieves product information for a given product identifier (GUID).
     * @param guid the unique identifier of the product to retrieve information for
     * @return a {@link Mono} emitting the product information encapsulated in a {@link ProductInfoDto},
     *         or an error if the operation fails
     */
    public Mono<ProductInfoDto> getProductInfo(UUID guid) {
        System.out.println("GUID:" + guid);

        return getAuthToken()
                .flatMap(token ->
                        webClientBuilder.build()
                                .get()
                                .uri(PRODUCT_GET_URL, guid)
                                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                                .retrieve()
                                .bodyToMono(String.class)
                                .flatMap(json -> {
                                    try {
                                        return Mono.just(objectMapper.readValue(json, ProductInfoDto.class));
                                    } catch (JsonProcessingException e) {
                                        return Mono.error(e);
                                    }
                                })
                );
    }

    /**
     * Retrieves an OAuth2 access token to be used for authentication in API requests.
     * @return a {@link Mono} emitting the access token as a {@link String}.
     */
    public Mono<String> getAuthToken() {

        WebClient webClient = WebClient.builder()
                .baseUrl(KEYCLOAK_GET_TOKEN_URL)
                .build();

        return webClient.post()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .body(BodyInserters
                        .fromFormData("grant_type", "password")
                        .with("client_id", "product-service")
                        .with("client_secret", "topsecret123")
                        .with("username", "product_user")
                        .with("password", "!QAZxdr5"))
                .retrieve()
                .bodyToMono(TokenResponseDto.class)
                .map(TokenResponseDto::getAccessToken);
    }
}
