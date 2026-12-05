package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.TrackingRequestDto;
import com.Logistics.Dtos.TrackingResponseDto;

public interface TrackingService {

	TrackingResponseDto createTracking(TrackingRequestDto dto);

    List<TrackingResponseDto> getAllTracking();

    TrackingResponseDto getTrackingById(Long id);

    List<TrackingResponseDto> getTrackingByShipmentId(Long shipmentId);
}
