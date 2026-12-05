package com.Logistics.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Logistics.Dtos.ShipmentItemRequestDto;
import com.Logistics.Dtos.ShipmentItemResponseDto;
import com.Logistics.Services.ShipmentItemService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/shipment-items")
@RequiredArgsConstructor
public class ShipmentItemController {

    private final ShipmentItemService shipmentItemService;

    // Create Shipment Item
    @PostMapping
    public ResponseEntity<ShipmentItemResponseDto> createShipmentItem(
            @Valid @RequestBody ShipmentItemRequestDto request) {

        ShipmentItemResponseDto response =
                shipmentItemService.createShipmentItem(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get Shipment Item by ID
    @GetMapping("/{id}")
    public ResponseEntity<ShipmentItemResponseDto> getShipmentItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                shipmentItemService.getShipmentItemById(id)
        );
    }

    // Get All Shipment Items
    @GetMapping
    public ResponseEntity<List<ShipmentItemResponseDto>> getAllShipmentItems() {

        return ResponseEntity.ok(
                shipmentItemService.getAllShipmentItems()
        );
    }

    // Get Shipment Items by Shipment ID
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<List<ShipmentItemResponseDto>> getItemsByShipmentId(
            @PathVariable Long shipmentId) {

        return ResponseEntity.ok(
                shipmentItemService.getItemsByShipmentId(shipmentId)
        );
    }

    // Update Shipment Item
    @PutMapping("/{id}")
    public ResponseEntity<ShipmentItemResponseDto> updateShipmentItem(
            @PathVariable Long id,
            @Valid @RequestBody ShipmentItemRequestDto request) {

        return ResponseEntity.ok(
                shipmentItemService.updateShipmentItem(id, request)
        );
    }

    // Delete Shipment Item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipmentItem(
            @PathVariable Long id) {

        shipmentItemService.deleteShipmentItem(id);

        return ResponseEntity.noContent().build();
    }
}
