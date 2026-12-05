package com.Logistics.DtoMapper;

import org.mapstruct.Mapper;

import com.Logistics.Dtos.WareHouseResponseDto;
import com.Logistics.Dtos.WarehouseRequestDto;
import com.Logistics.Entities.Warehouse;
@Mapper(componentModel = "spring")
public interface WarehouseDtosmapping {

	Warehouse toEntity(WarehouseRequestDto requestdto);

    WareHouseResponseDto toResponseDto(Warehouse warehouse);
}
