package com.Logistics.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Logistics.Dtos.InventoryRequestDto;
import com.Logistics.Dtos.InventoryResponseDto;
import com.Logistics.Services.InventoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventories")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // Create Inventory
    @PostMapping("create")
    public ResponseEntity<InventoryResponseDto> createInventory(
            @Valid @RequestBody InventoryRequestDto request) {

        InventoryResponseDto response =
                inventoryService.createInventory(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get Inventory by ID
    @GetMapping("getbyid/{id}")
    public ResponseEntity<InventoryResponseDto> getInventoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                inventoryService.getInventoryById(id)
        );
    }

    // Get All Inventory
    @GetMapping("getAll")
    public ResponseEntity<List<InventoryResponseDto>> getAllInventory() {

        return ResponseEntity.ok(
                inventoryService.getAllInventory()
        );
    }

    // Update Inventory
    @PutMapping("update/{id}")
    public ResponseEntity<InventoryResponseDto> updateInventory(
            @PathVariable Long id,
            @Valid @RequestBody InventoryRequestDto request) {

        return ResponseEntity.ok(
                inventoryService.updateInventory(id, request)
        );
    }

    // Delete Inventory
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deleteInventory(
            @PathVariable Long id) {

        inventoryService.deleteInventory(id);

        return ResponseEntity.noContent().build();
    }
}
