package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.InventoryRequestDto;
import com.Logistics.Dtos.InventoryResponseDto;

public interface InventoryService {

	InventoryResponseDto createInventory(InventoryRequestDto request);

    InventoryResponseDto getInventoryById(Long id);

    List<InventoryResponseDto> getAllInventory();

    InventoryResponseDto updateInventory(Long id, InventoryRequestDto request);

    void deleteInventory(Long id);
}
