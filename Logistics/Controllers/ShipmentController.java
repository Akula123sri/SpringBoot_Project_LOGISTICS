package com.Logistics.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Logistics.Dtos.ShipmentRequestDto;
import com.Logistics.Dtos.ShipmentResponseDto;
import com.Logistics.Services.ShipmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    // Create Shipment
    @PostMapping
    public ResponseEntity<ShipmentResponseDto> createShipment(
            @Valid @RequestBody ShipmentRequestDto request) {

        ShipmentResponseDto response =
                shipmentService.createShipment(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get Shipment by ID
    @GetMapping("/{id}")
    public ResponseEntity<ShipmentResponseDto> getShipmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                shipmentService.getShipmentById(id)
        );
    }

    // Get All Shipments
    @GetMapping
    public ResponseEntity<List<ShipmentResponseDto>> getAllShipments() {

        return ResponseEntity.ok(
                shipmentService.getAllShipments()
        );
    }

    // Update Shipment
    @PutMapping("/{id}")
    public ResponseEntity<ShipmentResponseDto> updateShipment(
            @PathVariable Long id,
            @Valid @RequestBody ShipmentRequestDto request) {

        return ResponseEntity.ok(
                shipmentService.updateShipment(id, request)
        );
    }

    // Delete Shipment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(
            @PathVariable Long id) {

        shipmentService.deleteShipment(id);

        return ResponseEntity.noContent().build();
    }
}
