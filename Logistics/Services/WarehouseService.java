package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.WareHouseResponseDto;
import com.Logistics.Dtos.WarehouseRequestDto;

public interface WarehouseService {

	WareHouseResponseDto createWarehouse(WarehouseRequestDto request);

    WareHouseResponseDto getWarehouseById(Long id);

    List<WareHouseResponseDto> getAllWarehouses();

    WareHouseResponseDto updateWarehouse(Long id, WarehouseRequestDto request);

    void deleteWarehouse(Long id);
}
