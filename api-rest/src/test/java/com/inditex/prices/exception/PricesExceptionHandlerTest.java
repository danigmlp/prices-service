package com.inditex.prices.exception;

import com.inditex.prices.api.models.ApiErrorResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class PricesExceptionHandlerTest {

    private final PricesExceptionHandler handler = new PricesExceptionHandler();

    @Test
    @DisplayName("Should return 409 CONFLICT and proper ApiErrorResponse when DuplicatePriceException is thrown")
    void shouldHandleDuplicatePriceException() {
        DuplicatePriceException exception = new DuplicatePriceException(0);

        ResponseEntity<ApiErrorResponse> response = handler.handleDuplicatePriceException(exception);
        
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());

        ApiErrorResponse body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.CONFLICT.value(), body.getStatus());
        assertEquals(HttpStatus.CONFLICT.getReasonPhrase(), body.getTitle());
        assertEquals(exception.getMessage(), body.getDetail());
    }

}
