package com.inditex.prices.controller;

import com.inditex.prices.api.models.PriceResponseDto;
import com.inditex.prices.mapper.PriceResponseMapperImpl;
import com.inditex.prices.model.Price;
import com.inditex.prices.port.in.GetApplicablePriceUseCase;
import org.instancio.Instancio;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {PriceController.class, PriceResponseMapperImpl.class})
class PriceControllerTest {

    @MockitoBean
    private GetApplicablePriceUseCase getApplicablePriceUseCase;

    @Autowired
    private PriceController priceController;

    @Test
    @DisplayName("Should return OK response and mapped DTO when price is found")
    void shouldReturnOkResponseWhenPriceFound() {
        Long productId = 35455L;
        Integer brandId = 1;
        LocalDateTime applicationDate = LocalDateTime.now();
        Price price = Instancio.create(Price.class);

        when(getApplicablePriceUseCase.getApplicablePrice(productId, brandId, applicationDate))
                .thenReturn(Optional.of(price));

        ResponseEntity<PriceResponseDto> response =
                priceController.getApplicablePrice(productId, brandId, applicationDate);

        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        PriceResponseDto dto = response.getBody();

        assertEquals(price.productId(), dto.getProductId());
        assertEquals(price.brandId(), dto.getBrandId());
        assertEquals(price.priceList(), dto.getPriceList());
        assertEquals(price.startDate(), dto.getStartDate());
        assertEquals(price.endDate(), dto.getEndDate());
        assertEquals(price.price(), dto.getPrice());
    }

    @Test
    @DisplayName("Should return 404 when price not found")
    void shouldReturnNotFoundWhenPriceNotFound() {
        Long productId = 35455L;
        Integer brandId = 1;
        LocalDateTime applicationDate = LocalDateTime.now();

        when(getApplicablePriceUseCase.getApplicablePrice(productId, brandId, applicationDate))
                .thenReturn(Optional.empty());


        ResponseEntity<PriceResponseDto> response =
                priceController.getApplicablePrice(productId, brandId, applicationDate);

        assertEquals(404, response.getStatusCode().value());
        assertNull(response.getBody());
    }

}
