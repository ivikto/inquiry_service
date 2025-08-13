package com.iprody.crm.inquiry_service.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.iprody.crm.inquiry_service.enums.Status;
import lombok.Data;

import java.util.UUID;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentStatusInfoDto {

    private UUID guid;
    private Status status;
}
