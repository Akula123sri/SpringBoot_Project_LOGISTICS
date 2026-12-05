package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.DeliveryRequestDto;
import com.Logistics.Dtos.DeliveryResponseDto;

public interface DeliveryService {

	 DeliveryResponseDto createDelivery(DeliveryRequestDto dto);

	    List<DeliveryResponseDto> getAllDeliveries();

	    DeliveryResponseDto getDeliveryById(Long id);

	    DeliveryResponseDto getDeliveryByShipmentId(Long shipmentId);
}
