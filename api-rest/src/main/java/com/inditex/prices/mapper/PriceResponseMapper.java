package com.inditex.prices.mapper;

import com.inditex.prices.api.models.PriceResponseDto;
import com.inditex.prices.model.Price;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PriceResponseMapper {

    PriceResponseDto toDto(Price price);

}
