package com.Logistics.DtoMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Logistics.Dtos.TrackingRequestDto;
import com.Logistics.Dtos.TrackingResponseDto;
import com.Logistics.Entities.Tracking;

@Mapper(componentModel = "spring")
public interface TrackingDtosMapping {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "shipment", ignore = true)
    Tracking toEntity(TrackingRequestDto dto);

    @Mapping(target = "shipmentId", source = "shipment.id")
    @Mapping(target = "trackingNumber", source = "shipment.trackingNumber")
    TrackingResponseDto toResponseDto(Tracking tracking);
}

