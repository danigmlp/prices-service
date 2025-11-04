package com.inditex.prices.usecase;

import com.inditex.prices.model.Price;
import com.inditex.prices.port.out.PricePort;
import org.instancio.Instancio;
import org.instancio.Select;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetApplicablePriceUseCaseImplTest {

    @Mock
    private PricePort pricePort;


    @InjectMocks
    private GetApplicablePriceUseCaseImpl useCase;

    @Test
    @DisplayName("Should return applicable price when repository and selector succeed")
    void shouldReturnApplicablePrice() {
        Long productId = 35455L;
        Integer brandId = 1;
        LocalDateTime applicationDate = LocalDateTime.now();

        Price lowPriority = Instancio.of(Price.class)
                .set(Select.field(Price::priority), 0)
                .create();

        Price highPriority = Instancio.of(Price.class)
                .set(Select.field(Price::priority), 1)
                .create();

        List<Price> prices = List.of(lowPriority, highPriority);

        when(pricePort.findApplicablePrices(productId, brandId, applicationDate))
                .thenReturn(prices);


        Optional<Price> result = useCase.getApplicablePrice(productId, brandId, applicationDate);


        assertThat(result)
                .isPresent()
                .contains(highPriority);

    }

    @Test
    @DisplayName("Should return empty when repository returns no prices")
    void shouldReturnEmptyWhenRepositoryReturnsEmptyList() {
        Long productId = 35455L;
        Integer brandId = 1;
        LocalDateTime applicationDate = LocalDateTime.now();

        when(pricePort.findApplicablePrices(productId, brandId, applicationDate))
                .thenReturn(List.of());

        Optional<Price> result = useCase.getApplicablePrice(productId, brandId, applicationDate);

        assertThat(result).isEmpty();
    }

}
