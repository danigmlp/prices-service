package com.inditex.prices.service;

import com.inditex.prices.exception.DuplicatePriceException;
import com.inditex.prices.model.Price;
import org.instancio.Instancio;
import org.instancio.Select;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceSelectorTest {

    @Test
    @DisplayName("Should select the price with the highest priority")
    void shouldSelectHighestPriorityPrice() {
        Price lowPriority = Instancio.of(Price.class)
                .set(Select.field(Price::priority), 0)
                .create();

        Price highPriority = Instancio.of(Price.class)
                .set(Select.field(Price::priority), 1)
                .create();

        Optional<Price> selected = PriceSelector.chooseApplicablePrice(List.of(lowPriority, highPriority));

        assertThat(selected)
                .isPresent()
                .contains(highPriority);
    }

    @Test
    @DisplayName("Should throw exception when multiple prices have the same priority")
    void shouldThrowWhenMultipleSamePriority() {
        Price price1 = Instancio.of(Price.class)
                .set(Select.field(Price::priority), 0)
                .create();

        Price price2 = Instancio.of(Price.class)
                .set(Select.field(Price::priority), 0)
                .create();

        assertThrows(DuplicatePriceException.class,
                () -> PriceSelector.chooseApplicablePrice(List.of(price1, price2)));
    }

    @Test
    @DisplayName("Should return empty when no prices are provided")
    void shouldReturnEmptyWhenNoPrices() {
        Optional<Price> result = PriceSelector.chooseApplicablePrice(List.of());
        assertThat(result).isEmpty();
    }


}
