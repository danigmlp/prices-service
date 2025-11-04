package com.inditex.prices.adapter;

import com.inditex.prices.mapper.PriceMapper;
import com.inditex.prices.model.Price;
import com.inditex.prices.port.out.PricePort;
import com.inditex.prices.repository.JpaPriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PriceAdapter implements PricePort {

    private final JpaPriceRepository jpaPriceRepository;

    private final PriceMapper priceMapper;

    @Override
    public List<Price> findApplicablePrices(Long productId, Integer brandId, LocalDateTime applicationDate) {
        return jpaPriceRepository
                .findByProductIdAndBrandIdAndStartDateBeforeAndEndDateAfter(
                        productId,
                        brandId,
                        applicationDate,
                        applicationDate
                )
                .stream()
                .map(priceMapper::toDomain)
                .toList();
    }
}
