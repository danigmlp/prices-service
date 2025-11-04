package com.inditex.prices.controller;

import com.inditex.prices.api.controllers.PricesApi;
import com.inditex.prices.api.models.PriceResponseDto;
import com.inditex.prices.mapper.PriceResponseMapper;
import com.inditex.prices.port.in.GetApplicablePriceUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
public class PriceController implements PricesApi {

    private final GetApplicablePriceUseCase getApplicablePriceUseCase;
    private final PriceResponseMapper priceResponseMapper;

    @Override
    public ResponseEntity<PriceResponseDto> getApplicablePrice(Long productId, Integer brandId,
                                                               LocalDateTime applicationDate) {
        return getApplicablePriceUseCase
                .getApplicablePrice(productId, brandId, applicationDate)
                .map(priceResponseMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
