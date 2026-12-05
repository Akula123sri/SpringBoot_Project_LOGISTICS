package com.Logistics.DtoMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Logistics.Dtos.InventoryRequestDto;
import com.Logistics.Dtos.InventoryResponseDto;
import com.Logistics.Entities.Inventory;

@Mapper(componentModel = "spring")
public interface InventoryDtosMapping {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "warehouse", ignore = true)
    @Mapping(target = "product", ignore = true)
    Inventory toEntity(InventoryRequestDto dto);

    @Mapping(target = "warehouseId", source = "warehouse.id")
    @Mapping(target = "warehouseName", source = "warehouse.name")
    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "sku", source = "product.sku")
    InventoryResponseDto toResponseDto(Inventory inventory);
}

