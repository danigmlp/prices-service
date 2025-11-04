package com.inditex.prices.model;

import java.time.LocalDateTime;


public record Price(
        Integer brandId,
        Long productId,
        Integer priceList,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Integer priority,
        Double price,
        String curr
) {
}