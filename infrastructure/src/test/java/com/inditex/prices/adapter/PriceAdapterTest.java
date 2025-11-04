package com.inditex.prices.adapter;

import com.inditex.prices.entity.PriceEntity;
import com.inditex.prices.mapper.PriceMapperImpl;
import com.inditex.prices.model.Price;
import com.inditex.prices.repository.JpaPriceRepository;
import org.instancio.Instancio;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {PriceAdapter.class, PriceMapperImpl.class})
public class PriceAdapterTest {

    @MockitoBean
    private JpaPriceRepository jpaPriceRepository;

    @Autowired
    private PriceAdapter priceRepositoryAdapter;

    @Test
    @DisplayName("Should return price when repository return results")
    void shouldReturnApplicablePrice() {
        Long productId = 35455L;
        Integer brandId = 1;
        LocalDateTime applicationDate = LocalDateTime.now();
        PriceEntity priceEntity = Instancio.create(PriceEntity.class);

        when(this.jpaPriceRepository.findByProductIdAndBrandIdAndStartDateBeforeAndEndDateAfter(productId, brandId,
                applicationDate, applicationDate)).thenReturn(List.of(priceEntity));

        List<Price> prices = this.priceRepositoryAdapter.findApplicablePrices(productId, brandId, applicationDate);

        assertFalse(prices.isEmpty());
        assertEquals(priceEntity.getBrandId(), prices.getFirst().brandId());
        assertEquals(priceEntity.getProductId(), prices.getFirst().productId());
        assertEquals(priceEntity.getPriceList(), prices.getFirst().priceList());
        assertEquals(priceEntity.getStartDate(), prices.getFirst().startDate());
        assertEquals(priceEntity.getEndDate(), prices.getFirst().endDate());
        assertEquals(priceEntity.getPriority(), prices.getFirst().priority());
        assertEquals(priceEntity.getPrice(), prices.getFirst().price());
        assertEquals(priceEntity.getCurr(), prices.getFirst().curr());

    }

    @Test
    @DisplayName("Should return empty list when repository return empty values")
    void shouldReturnEmptyList() {
        Long productId = 35455L;
        Integer brandId = 1;
        LocalDateTime applicationDate = LocalDateTime.now();

        when(this.jpaPriceRepository.findByProductIdAndBrandIdAndStartDateBeforeAndEndDateAfter(productId, brandId,
                applicationDate, applicationDate)).thenReturn(List.of());

        List<Price> prices = this.priceRepositoryAdapter.findApplicablePrices(productId, brandId, applicationDate);

        assertTrue(prices.isEmpty());

    }


}
