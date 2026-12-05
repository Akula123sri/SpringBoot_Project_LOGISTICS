package com.Logistics.ServiceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Logistics.DtoMapper.ShipmentDtosMapping;
import com.Logistics.Dtos.ShipmentRequestDto;
import com.Logistics.Dtos.ShipmentResponseDto;
import com.Logistics.Entities.Customer;
import com.Logistics.Entities.Warehouse;
import com.Logistics.Entities.Shipment;
import com.Logistics.Exceptions.DuplicateResourceException;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.CustomerRepository;
import com.Logistics.Repositories.ShipmentRepository;
import com.Logistics.Repositories.WarehouseRepository;
import com.Logistics.Services.ShipmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentServiceImp implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final CustomerRepository customerRepository;
    private final WarehouseRepository warehouseRepository;
    private final ShipmentDtosMapping shipmentMapping;

    // Create Shipment
    @Override
    public ShipmentResponseDto createShipment(ShipmentRequestDto request) {

        // Check duplicate tracking number
        if (shipmentRepository.existsByTrackingNumber(request.getTrackingNumber())) {
            throw new DuplicateResourceException(
                    "Tracking number already exists: " + request.getTrackingNumber()
            );
        }

        // Fetch existing customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with ID: " + request.getCustomerId()
                ));

        // Fetch origin warehouse
        Warehouse originWarehouse = warehouseRepository.findById(request.getOriginWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Origin warehouse not found with ID: " + request.getOriginWarehouseId()
                ));

        // Fetch destination warehouse
        Warehouse destinationWarehouse = warehouseRepository.findById(request.getDestinationWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Destination warehouse not found with ID: " + request.getDestinationWarehouseId()
                ));

        Shipment shipment = shipmentMapping.toEntity(request);

        shipment.setCustomer(customer);
        shipment.setOriginWarehouse(originWarehouse);
        shipment.setDestinationWarehouse(destinationWarehouse);

        // Status defaults to CREATED in the entity
        Shipment savedShipment = shipmentRepository.save(shipment);

        return shipmentMapping.toResponseDto(savedShipment);
    }

    // Get Shipment by ID
    @Override
    @Transactional(readOnly = true)
    public ShipmentResponseDto getShipmentById(Long id) {

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with ID: " + id
                ));

        return shipmentMapping.toResponseDto(shipment);
    }

    // Get All Shipments
    @Override
    @Transactional(readOnly = true)
    public List<ShipmentResponseDto> getAllShipments() {

        return shipmentRepository.findAll()
                .stream()
                .map(shipmentMapping::toResponseDto)
                .toList();
    }

    // Update Shipment
    @Override
    public ShipmentResponseDto updateShipment(Long id, ShipmentRequestDto request) {

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with ID: " + id
                ));

        // Check duplicate tracking number, excluding current shipment
        if (shipmentRepository.existsByTrackingNumberAndIdNot(
                request.getTrackingNumber(), id)) {

            throw new DuplicateResourceException(
                    "Tracking number already exists: " + request.getTrackingNumber()
            );
        }

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with ID: " + request.getCustomerId()
                ));

        Warehouse originWarehouse = warehouseRepository.findById(request.getOriginWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Origin warehouse not found with ID: " + request.getOriginWarehouseId()
                ));

        Warehouse destinationWarehouse = warehouseRepository.findById(request.getDestinationWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Destination warehouse not found with ID: " + request.getDestinationWarehouseId()
                ));

        shipment.setTrackingNumber(request.getTrackingNumber());
        shipment.setCustomer(customer);
        shipment.setOriginWarehouse(originWarehouse);
        shipment.setDestinationWarehouse(destinationWarehouse);

        // Keep the existing shipment status unchanged
        Shipment updatedShipment = shipmentRepository.save(shipment);

        return shipmentMapping.toResponseDto(updatedShipment);
    }

    // Delete Shipment
    @Override
    public void deleteShipment(Long id) {

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with ID: " + id
                ));

        shipmentRepository.delete(shipment);
    }
}
