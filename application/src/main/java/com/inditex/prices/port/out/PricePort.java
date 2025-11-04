package com.inditex.prices.port.out;

import com.inditex.prices.model.Price;

import java.time.LocalDateTime;
import java.util.List;

public interface PricePort {
    List<Price> findApplicablePrices(Long productId, Integer brandId, LocalDateTime applicationDate);
}
