package com.Logistics.DtoMapper;

import org.mapstruct.Mapper;

import com.Logistics.Dtos.ProductRequestDto;
import com.Logistics.Dtos.ProductResponseDto;
import com.Logistics.Entities.Product;

@Mapper(componentModel = "spring")
public interface ProductDtosMapping {

    Product toEntity(ProductRequestDto productdto);

    ProductResponseDto toResponseDto(Product product);
}


