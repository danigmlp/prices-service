package com.inditex.prices.usecase;

import com.inditex.prices.model.Price;
import com.inditex.prices.port.in.GetApplicablePriceUseCase;
import com.inditex.prices.port.out.PricePort;
import com.inditex.prices.service.PriceSelector;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class GetApplicablePriceUseCaseImpl implements GetApplicablePriceUseCase {

    private final PricePort pricePort;

    @Override
    public Optional<Price> getApplicablePrice(Long productId, Integer brandId, LocalDateTime applicationDate) {
        List<Price> prices = this.pricePort.findApplicablePrices(productId, brandId, applicationDate);
        return PriceSelector.chooseApplicablePrice(prices);
    }
}
