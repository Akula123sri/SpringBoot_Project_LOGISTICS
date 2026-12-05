package com.Logistics.ServiceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Logistics.DtoMapper.WarehouseDtosmapping;
import com.Logistics.Dtos.WareHouseResponseDto;
import com.Logistics.Dtos.WarehouseRequestDto;
import com.Logistics.Entities.Warehouse;
import com.Logistics.Exceptions.DuplicateResourceException;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.WarehouseRepository;
import com.Logistics.Services.WarehouseService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseServiceImp implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final WarehouseDtosmapping warehouseMapping;

    @Override
    public WareHouseResponseDto createWarehouse(WarehouseRequestDto request) {

        if (warehouseRepository.existsByWarehouseCode(request.getWarehouseCode())) {
            throw new DuplicateResourceException(
                "Warehouse code already exists: " + request.getWarehouseCode()
            );
        }

        Warehouse warehouse = warehouseMapping.toEntity(request);

        Warehouse savedWarehouse = warehouseRepository.save(warehouse);

        return warehouseMapping.toResponseDto(savedWarehouse);
    }

    @Override
    @Transactional(readOnly = true)
    public WareHouseResponseDto getWarehouseById(Long id) {

        Warehouse warehouse = warehouseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Warehouse not found with ID: " + id
            ));

        return warehouseMapping.toResponseDto(warehouse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WareHouseResponseDto> getAllWarehouses() {

        return warehouseRepository.findAll()
            .stream()
            .map(warehouseMapping::toResponseDto)
            .toList();
    }

    @Override
    public WareHouseResponseDto updateWarehouse(Long id, WarehouseRequestDto request) {

        Warehouse warehouse = warehouseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Warehouse not found with ID: " + id
            ));

        if (!warehouse.getWarehouseCode().equals(request.getWarehouseCode())
                && warehouseRepository.existsByWarehouseCode(request.getWarehouseCode())) {
            throw new DuplicateResourceException(
                "Warehouse code already exists: " + request.getWarehouseCode()
            );
        }

        warehouse.setWarehouseCode(request.getWarehouseCode());
        warehouse.setName(request.getName());
        warehouse.setAddress(request.getAddress());
        warehouse.setCity(request.getCity());

        Warehouse updatedWarehouse = warehouseRepository.save(warehouse);

        return warehouseMapping.toResponseDto(updatedWarehouse);
    }

    @Override
    public void deleteWarehouse(Long id) {

        Warehouse warehouse = warehouseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Warehouse not found with ID: " + id
            ));

        warehouseRepository.delete(warehouse);
    }
}
