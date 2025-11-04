package com.inditex.prices.exception;

import com.inditex.prices.api.models.ApiErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class PricesExceptionHandler {

    @ExceptionHandler(DuplicatePriceException.class)
    public ResponseEntity<ApiErrorResponse> handleDuplicatePriceException(DuplicatePriceException exception) {
        return this.handleRestException(exception, HttpStatus.CONFLICT);
    }

    private ResponseEntity<ApiErrorResponse> handleRestException(Exception exception, HttpStatus status) {
        log.error("{}: {}", exception.getClass().getSimpleName(), exception.getMessage());
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setStatus(status.value());
        apiErrorResponse.setTitle(status.getReasonPhrase());
        apiErrorResponse.setDetail(exception.getMessage());
        return ResponseEntity.status(status).body(apiErrorResponse);
    }

}
