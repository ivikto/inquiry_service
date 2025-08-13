package com.iprody.crm.inquiry_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TokenResponseDto {

    @JsonProperty("access_token")
    private String accessToken;
}
