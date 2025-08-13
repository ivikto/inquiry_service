package com.iprody.crm.inquiry_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Bad request exception.
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public final class BadRequestException extends RuntimeException {
    /**
     * Exception.
     */
    public BadRequestException(String message) {
        super(message);
    }
}
