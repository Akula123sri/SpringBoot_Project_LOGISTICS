package com.Logistics.DtoMapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Logistics.Dtos.ShipmentItemRequestDto;
import com.Logistics.Dtos.ShipmentItemResponseDto;
import com.Logistics.Entities.ShipmentItem;

@Mapper(componentModel = "spring")
public interface ShipmentItemDtosMapping {

    // Request DTO to Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "shipment", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "unitPrice", ignore = true)
    ShipmentItem toEntity(ShipmentItemRequestDto dto);

    // Entity to Response DTO
    @Mapping(target = "shipmentId", source = "shipment.id")
    @Mapping(target = "trackingNumber", source = "shipment.trackingNumber")
    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "sku", source = "product.sku")
    ShipmentItemResponseDto toResponseDto(ShipmentItem shipmentItem);
}
