
package com.Logistics.ServiceImplementation;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Logistics.DtoMapper.TrackingDtosMapping;
import com.Logistics.Dtos.TrackingRequestDto;
import com.Logistics.Dtos.TrackingResponseDto;
import com.Logistics.Entities.Inventory;
import com.Logistics.Entities.Shipment;
import com.Logistics.Entities.ShipmentItem;
import com.Logistics.Entities.Tracking;
import com.Logistics.Enums.ShipmentStatus;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.InventoryRepository;
import com.Logistics.Repositories.ShipmentItemRepository;
import com.Logistics.Repositories.ShipmentRepository;
import com.Logistics.Repositories.TrackingRepository;
import com.Logistics.Services.TrackingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TrackingServiceImp implements TrackingService {

    private final TrackingRepository trackingRepository;
    private final ShipmentRepository shipmentRepository;
    private final ShipmentItemRepository shipmentItemRepository;
    private final InventoryRepository inventoryRepository;
    private final TrackingDtosMapping trackingDtosMapping;

    @Override
    public TrackingResponseDto createTracking(TrackingRequestDto dto) {

        // 1. Fetch shipment
        Shipment shipment = shipmentRepository.findById(dto.getShipmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with ID: " + dto.getShipmentId()));

        ShipmentStatus previousStatus = shipment.getStatus();
        ShipmentStatus newStatus = dto.getStatus();

        // 2. Validate status transition
        if (!isValidTransition(previousStatus, newStatus)) {
            throw new IllegalStateException(
                    "Invalid shipment status transition: "
                    + previousStatus + " -> " + newStatus);
        }

        // 3. Deduct inventory when shipment is picked up
        if (newStatus == ShipmentStatus.PICKED_UP) {
            deductInventory(shipment);
        }

        // 4. Create tracking entity
        Tracking tracking = trackingDtosMapping.toEntity(dto);

        tracking.setShipment(shipment);

        if (tracking.getOccurredAt() == null) {
            tracking.setOccurredAt(LocalDateTime.now());
        }

        // 5. Update shipment status
        shipment.setStatus(newStatus);

        // 6. Save tracking history
        Tracking savedTracking = trackingRepository.save(tracking);

        return trackingDtosMapping.toResponseDto(savedTracking);
    }

    // Inventory deduction logic
    private void deductInventory(Shipment shipment) {

        List<ShipmentItem> items =
                shipmentItemRepository.findByShipment_Id(shipment.getId());

        if (items.isEmpty()) {
            throw new IllegalStateException(
                    "Cannot pick up shipment without shipment items");
        }

        Long warehouseId = shipment.getOriginWarehouse().getId();

        for (ShipmentItem item : items) {

            Long productId = item.getProduct().getId();

            Inventory inventory = inventoryRepository
                    .findByWarehouse_IdAndProduct_Id(warehouseId, productId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Inventory not found for product ID: " + productId
                            + " in warehouse ID: " + warehouseId));

            Integer availableQuantity = inventory.getQuantity();
            Integer requiredQuantity = item.getQuantity();

            // Check available stock
            if (availableQuantity < requiredQuantity) {
                throw new IllegalStateException(
                        "Insufficient stock for product ID: " + productId
                        + ". Available: " + availableQuantity
                        + ", Required: " + requiredQuantity);
            }

            // Deduct stock
            inventory.setQuantity(
                    availableQuantity - requiredQuantity);
        }
    }

    // Shipment status transition validation
    private boolean isValidTransition(
            ShipmentStatus current,
            ShipmentStatus next) {

        if (current == null || next == null || current == next) {
            return false;
        }

        return switch (current) {

            case CREATED ->
                    next == ShipmentStatus.CONFIRMED
                    || next == ShipmentStatus.CANCELLED;

            case CONFIRMED ->
                    next == ShipmentStatus.PICKED_UP
                    || next == ShipmentStatus.CANCELLED;

            case PICKED_UP ->
                    next == ShipmentStatus.IN_TRANSIT;

            case IN_TRANSIT ->
                    next == ShipmentStatus.ARRIVED_AT_DESTINATION;

            case ARRIVED_AT_DESTINATION ->
                    next == ShipmentStatus.OUT_FOR_DELIVERY;

            case OUT_FOR_DELIVERY ->
                    next == ShipmentStatus.DELIVERED;

            case DELIVERED, CANCELLED -> false;
        };
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrackingResponseDto> getAllTracking() {

        return trackingRepository.findAll()
                .stream()
                .map(trackingDtosMapping::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TrackingResponseDto getTrackingById(Long id) {

        Tracking tracking = trackingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tracking record not found with ID: " + id));

        return trackingDtosMapping.toResponseDto(tracking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrackingResponseDto> getTrackingByShipmentId(
            Long shipmentId) {

        if (!shipmentRepository.existsById(shipmentId)) {
            throw new ResourceNotFoundException(
                    "Shipment not found with ID: " + shipmentId);
        }

        return trackingRepository.findByShipment_Id(shipmentId)
                .stream()
                .map(trackingDtosMapping::toResponseDto)
                .toList();
    }
}
