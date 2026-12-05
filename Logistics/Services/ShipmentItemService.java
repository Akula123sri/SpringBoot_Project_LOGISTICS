package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.ShipmentItemRequestDto;
import com.Logistics.Dtos.ShipmentItemResponseDto;

public interface ShipmentItemService {

	ShipmentItemResponseDto createShipmentItem(ShipmentItemRequestDto request);

    ShipmentItemResponseDto getShipmentItemById(Long id);

    List<ShipmentItemResponseDto> getAllShipmentItems();

    List<ShipmentItemResponseDto> getItemsByShipmentId(Long shipmentId);

    ShipmentItemResponseDto updateShipmentItem(Long id, ShipmentItemRequestDto request);

    void deleteShipmentItem(Long id);
}
