package com.Logistics.DtoMapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Logistics.Dtos.DeliveryRequestDto;
import com.Logistics.Dtos.DeliveryResponseDto;
import com.Logistics.Entities.Delivery;

@Mapper(componentModel = "spring")
public interface DeliveryDtosMapping {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "shipment", ignore = true)
    @Mapping(target = "deliveredAt", ignore = true)
    Delivery toEntity(DeliveryRequestDto dto);

    @Mapping(target = "shipmentId", source = "shipment.id")
    @Mapping(target = "trackingNumber", source = "shipment.trackingNumber")
    DeliveryResponseDto toResponseDto(Delivery delivery);
}

