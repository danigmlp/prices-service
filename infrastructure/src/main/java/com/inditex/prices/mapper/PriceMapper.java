package com.inditex.prices.mapper;

import com.inditex.prices.entity.PriceEntity;
import com.inditex.prices.model.Price;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PriceMapper {

    Price toDomain(PriceEntity entity);

    @Mapping(target = "id", ignore = true)
    PriceEntity toEntity(Price domain);

}
