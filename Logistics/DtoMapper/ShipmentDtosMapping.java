package com.Logistics.DtoMapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Logistics.Dtos.ShipmentRequestDto;
import com.Logistics.Dtos.ShipmentResponseDto;
import com.Logistics.Entities.Shipment;

@Mapper(componentModel = "spring")
public interface ShipmentDtosMapping {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "originWarehouse", ignore = true)
    @Mapping(target = "destinationWarehouse", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "trackingHistory", ignore = true)
    @Mapping(target = "delivery", ignore = true)
    Shipment toEntity(ShipmentRequestDto dto);

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName", source = "customer.name")
    @Mapping(target = "originWarehouseId", source = "originWarehouse.id")
    @Mapping(target = "originWarehouseName", source = "originWarehouse.name")
    @Mapping(target = "destinationWarehouseId", source = "destinationWarehouse.id")
    @Mapping(target = "destinationWarehouseName", source = "destinationWarehouse.name")
    ShipmentResponseDto toResponseDto(Shipment shipment);
}
