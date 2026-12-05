package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.ShipmentRequestDto;
import com.Logistics.Dtos.ShipmentResponseDto;

public interface ShipmentService {

	ShipmentResponseDto createShipment(ShipmentRequestDto request);

    ShipmentResponseDto getShipmentById(Long id);

    List<ShipmentResponseDto> getAllShipments();

    ShipmentResponseDto updateShipment(Long id, ShipmentRequestDto request);

    void deleteShipment(Long id);
}
