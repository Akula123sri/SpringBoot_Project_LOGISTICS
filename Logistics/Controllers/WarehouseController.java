package com.Logistics.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Logistics.Dtos.WareHouseResponseDto;
import com.Logistics.Dtos.WarehouseRequestDto;
import com.Logistics.Services.WarehouseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {
     @Autowired
    private final WarehouseService warehouseService;

    // Create Warehouse
    @PostMapping("create")
    public ResponseEntity<WareHouseResponseDto> createWarehouse(
            @Valid @RequestBody WarehouseRequestDto request) {

        WareHouseResponseDto response = warehouseService.createWarehouse(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get Warehouse By ID
    @GetMapping("getbyid/{id}")
    public ResponseEntity<WareHouseResponseDto> getWarehouseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(warehouseService.getWarehouseById(id));
    }

    // Get All Warehouses
    @GetMapping("getAll")
    public ResponseEntity<List<WareHouseResponseDto>> getAllWarehouses() {

        return ResponseEntity.ok(warehouseService.getAllWarehouses());
    }

    // Update Warehouse
    @PutMapping("update/{id}")
    public ResponseEntity<WareHouseResponseDto> updateWarehouse(
            @PathVariable Long id,
            @Valid @RequestBody WarehouseRequestDto request) {

        return ResponseEntity.ok(warehouseService.updateWarehouse(id, request));
    }

    // Delete Warehouse
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable Long id) {

        warehouseService.deleteWarehouse(id);

        return ResponseEntity.noContent().build();
    }
}

