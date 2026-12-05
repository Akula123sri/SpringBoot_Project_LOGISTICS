package com.Logistics.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Logistics.Dtos.TrackingRequestDto;
import com.Logistics.Dtos.TrackingResponseDto;
import com.Logistics.Services.TrackingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final TrackingService trackingService;

    // Create a tracking event
    @PostMapping
    public ResponseEntity<TrackingResponseDto> createTracking(
            @Valid @RequestBody TrackingRequestDto dto) {

        return new ResponseEntity<>(
                trackingService.createTracking(dto),
                HttpStatus.CREATED);
    }

    // Get all tracking records
    @GetMapping
    public ResponseEntity<List<TrackingResponseDto>> getAllTracking() {

        return ResponseEntity.ok(trackingService.getAllTracking());
    }

    // Get tracking record by ID
    @GetMapping("/{id}")
    public ResponseEntity<TrackingResponseDto> getTrackingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(trackingService.getTrackingById(id));
    }

    // Get tracking history by shipment ID
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<List<TrackingResponseDto>> getTrackingByShipmentId(
            @PathVariable Long shipmentId) {

        return ResponseEntity.ok(
                trackingService.getTrackingByShipmentId(shipmentId));
    }
}

