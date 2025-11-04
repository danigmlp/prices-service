package com.inditex.prices.port.in;

import com.inditex.prices.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface GetApplicablePriceUseCase {
    Optional<Price> getApplicablePrice(Long productId, Integer brandId, LocalDateTime applicationDate);
}
