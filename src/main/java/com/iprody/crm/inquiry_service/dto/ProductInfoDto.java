package com.iprody.crm.inquiry_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductInfoDto {

    @JsonProperty("price")
    private BigDecimal price;
    @JsonProperty("currency")
    private String currency;
}
