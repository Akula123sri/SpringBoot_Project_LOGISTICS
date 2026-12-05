package com.Logistics.Controllers;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Logistics.Dtos.DeliveryRequestDto;
import com.Logistics.Dtos.DeliveryResponseDto;
import com.Logistics.Services.DeliveryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    // Create delivery record
    @PostMapping
    public ResponseEntity<DeliveryResponseDto> createDelivery(
            @Valid @RequestBody DeliveryRequestDto dto) {

        return new ResponseEntity<>(
                deliveryService.createDelivery(dto),
                HttpStatus.CREATED);
    }

    // Get all deliveries
    @GetMapping
    public ResponseEntity<List<DeliveryResponseDto>> getAllDeliveries() {

        return ResponseEntity.ok(deliveryService.getAllDeliveries());
    }

    // Get delivery by ID
    @GetMapping("/{id}")
    public ResponseEntity<DeliveryResponseDto> getDeliveryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(deliveryService.getDeliveryById(id));
    }

    // Get delivery by shipment ID
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<DeliveryResponseDto> getDeliveryByShipmentId(
            @PathVariable Long shipmentId) {

        return ResponseEntity.ok(
                deliveryService.getDeliveryByShipmentId(shipmentId));
    }
}

