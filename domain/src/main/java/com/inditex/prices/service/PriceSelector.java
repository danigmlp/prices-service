package com.inditex.prices.service;

import com.inditex.prices.exception.DuplicatePriceException;
import com.inditex.prices.model.Price;
import lombok.experimental.UtilityClass;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Utility class responsible for selecting the applicable price from a list of prices.
 * <p>
 * This component implements the logic that determines which {@link Price}
 * should be applied when multiple price rates are valid for the same product and date range.
 * </p>
 *
 * <p>
 * The selection is based on the price priority ({@link Price#priority()}):
 * the price with the highest priority is chosen. If multiple prices share
 * the same highest priority, a {@link DuplicatePriceException} is thrown.
 * </p>
 */
@UtilityClass
public class PriceSelector {

    /**
     * Selects the applicable {@link Price} from a list of available prices,
     * choosing the one with the highest priority.
     *
     * @param prices list of available prices. May be {@code null} or empty.
     * @return an {@link Optional} containing the applicable price if present,
     * or empty if the list is {@code null} or contains no elements.
     * @throws DuplicatePriceException if multiple prices have the same highest priority.
     */
    public static Optional<Price> chooseApplicablePrice(List<Price> prices) {
        if (prices == null || prices.isEmpty()) {
            return Optional.empty();
        }

        Optional<Price> maxPriorityPrice = prices.stream()
                .max(Comparator.comparing(Price::priority));

        long duplicates = prices.stream()
                .filter(p -> p.priority().equals(maxPriorityPrice.get().priority()))
                .count();

        if (duplicates > 1) {
            throw new DuplicatePriceException(maxPriorityPrice.get().priority());
        }

        return maxPriorityPrice;
    }

}
