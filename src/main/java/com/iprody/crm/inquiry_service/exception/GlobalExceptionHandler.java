package com.iprody.crm.inquiry_service.exception;

import com.iprody.crm.inquiry_service.dto.ErrorResponseDto;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerErrorException;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.ServerWebInputException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Not found
     */
    @ExceptionHandler(ChangeSetPersister.NotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFound(ChangeSetPersister.NotFoundException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), exchange);
    }

    /**
     * Inquiry Create Exception
     */
    @ExceptionHandler(InquiryCreateException.class)
    public ResponseEntity<ErrorResponseDto> handleInquiryCreateException(InquiryCreateException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), exchange);
    }

    /**
     * Inquiry Not Found Exception
     */
    @ExceptionHandler(InquiryNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleInquiryNotFoundException(InquiryNotFoundException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), exchange);
    }

    /**
     * Inquiry Update Exception
     */
    @ExceptionHandler(InquiryUpdateException.class)
    public ResponseEntity<ErrorResponseDto> handleInquiryUpdateException(InquiryUpdateException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), exchange);
    }

    /**
     * Bad Request Exception
     */
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponseDto> handleBadRequestException(BadRequestException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), exchange);
    }

    /**
     * Server error
     */
    @ExceptionHandler(ServerErrorException.class)
    public ResponseEntity<ErrorResponseDto> handleServerError(ServerErrorException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Неверный формат параметра: " + ex.getMessage(), exchange);
    }
    /**
     * Illegal argument
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleBadRequest(IllegalArgumentException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), exchange);
    }
    /**
     * Exception
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGeneric(Exception ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), exchange);
    }
    /**
     * Other error's
     */
    @ExceptionHandler(Throwable.class)
    public ResponseEntity<ErrorResponseDto> handleAllOtherErrors(Throwable ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), exchange);
    }
    /**
     * Web Exchange Bind Exception
     */
    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationException(
            WebExchangeBindException ex, ServerWebExchange exchange) {

        String message = ex.getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        log.error("Ошибка при создании Inquiry: {}",message);

        return buildResponse(HttpStatus.BAD_REQUEST, message, exchange);
    }

    /**
     * Handles exceptions of type {@link ConstraintViolationException}.
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponseDto> handleConstraintViolationException(ConstraintViolationException ex, ServerWebExchange exchange) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), exchange);
    }
    /**
     * Web Exchange Bind Exception
     */
    @ExceptionHandler(ServerWebInputException.class)
    public ResponseEntity<ErrorResponseDto> handleMissingRequestBody(
            ServerWebExchange exchange) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Тело запроса отсутствует или некорректно", exchange);
    }

    /**
     * Build response (ErrorResponseDto)
     */
    private ResponseEntity<ErrorResponseDto> buildResponse(HttpStatus status, String message, ServerWebExchange exchange) {
        return ResponseEntity.status(status).body(new ErrorResponseDto(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                exchange.getRequest().getPath().value()
        ));
    }
}
