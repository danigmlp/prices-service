package com.inditex.prices.repository;

import com.inditex.prices.entity.PriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface JpaPriceRepository extends JpaRepository<PriceEntity, Long> {
    List<PriceEntity> findByProductIdAndBrandIdAndStartDateBeforeAndEndDateAfter(
            Long productId,
            Integer brandId,
            LocalDateTime applicationDate1,
            LocalDateTime applicationDate2
    );
}
