package com.Logistics.ServiceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import com.Logistics.DtoMapper.InventoryDtosMapping;
import com.Logistics.Dtos.InventoryRequestDto;
import com.Logistics.Dtos.InventoryResponseDto;
import com.Logistics.Entities.Inventory;
import com.Logistics.Entities.Warehouse;
import com.Logistics.Entities.Product;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.InventoryRepository;
import com.Logistics.Repositories.ProductRepository;
import com.Logistics.Repositories.WarehouseRepository;
import com.Logistics.Services.InventoryService;
import com.Logistics.Exceptions.DuplicateResourceException;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImp implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final InventoryDtosMapping inventoryMapping;

    // Create Inventory
    @Override
    public InventoryResponseDto createInventory(InventoryRequestDto request) {

        Warehouse warehouse = warehouseRepository.findById(request.getWarehouseId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Warehouse not found with ID: " + request.getWarehouseId()
            ));

        Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + request.getProductId()
            ));

        if (inventoryRepository.existsByWarehouse_IdAndProduct_Id(
                request.getWarehouseId(), request.getProductId())) {

            throw new DuplicateResourceException(
                "Inventory already exists for this warehouse and product"
            );
        }

        Inventory inventory = inventoryMapping.toEntity(request);

        inventory.setWarehouse(warehouse);
        inventory.setProduct(product);

        Inventory savedInventory = inventoryRepository.save(inventory);

        return inventoryMapping.toResponseDto(savedInventory);
    }

    // Get Inventory By ID
    @Override
    @Transactional(readOnly = true)
    public InventoryResponseDto getInventoryById(Long id) {

        Inventory inventory = inventoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Inventory not found with ID: " + id
            ));

        return inventoryMapping.toResponseDto(inventory);
    }

    // Get All Inventory
    @Override
    @Transactional(readOnly = true)
    public List<InventoryResponseDto> getAllInventory() {

        return inventoryRepository.findAll()
            .stream()
            .map(inventoryMapping::toResponseDto)
            .toList();
    }

    // Update Inventory
    @Override
    public InventoryResponseDto updateInventory(
            Long id, InventoryRequestDto request) {

        Inventory inventory = inventoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Inventory not found with ID: " + id
            ));

        Warehouse warehouse = warehouseRepository.findById(request.getWarehouseId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Warehouse not found with ID: " + request.getWarehouseId()
            ));

        Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + request.getProductId()
            ));

        if (inventoryRepository.existsByWarehouse_IdAndProduct_IdAndIdNot(
                request.getWarehouseId(), request.getProductId(), id)) {

            throw new DuplicateResourceException(
                "Inventory already exists for this warehouse and product"
            );
        }

        inventory.setWarehouse(warehouse);
        inventory.setProduct(product);
        inventory.setQuantity(request.getQuantity());

        Inventory updatedInventory = inventoryRepository.save(inventory);

        return inventoryMapping.toResponseDto(updatedInventory);
    }

    // Delete Inventory
    @Override
    public void deleteInventory(Long id) {

        Inventory inventory = inventoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Inventory not found with ID: " + id
            ));

        inventoryRepository.delete(inventory);
    }
}

