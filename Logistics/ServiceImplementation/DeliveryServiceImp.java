package com.Logistics.ServiceImplementation;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Logistics.DtoMapper.DeliveryDtosMapping;
import com.Logistics.Dtos.DeliveryRequestDto;
import com.Logistics.Dtos.DeliveryResponseDto;
import com.Logistics.Entities.Delivery;
import com.Logistics.Entities.Shipment;
import com.Logistics.Entities.Tracking;
import com.Logistics.Enums.ShipmentStatus;
import com.Logistics.Exceptions.DuplicateResourceException;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.DeliveryRepository;
import com.Logistics.Repositories.ShipmentRepository;
import com.Logistics.Repositories.TrackingRepository;
import com.Logistics.Services.DeliveryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryServiceImp implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final ShipmentRepository shipmentRepository;
    private final TrackingRepository trackingRepository;
    private final DeliveryDtosMapping deliveryDtosMapping;


@Override
public DeliveryResponseDto createDelivery(DeliveryRequestDto dto) {

    // 1. Fetch existing shipment
    Shipment shipment = shipmentRepository.findById(dto.getShipmentId())
            .orElseThrow(() -> new ResourceNotFoundException(
                    "Shipment not found with ID: " + dto.getShipmentId()));

    // 2. Check duplicate delivery
    if (deliveryRepository.existsByShipment_Id(dto.getShipmentId())) {
        throw new DuplicateResourceException(
                "Delivery already exists for shipment ID: " + dto.getShipmentId());
    }

    // 3. Validate shipment status
    if (shipment.getStatus() != ShipmentStatus.OUT_FOR_DELIVERY) {
        throw new IllegalStateException(
                "Shipment must be OUT_FOR_DELIVERY before completing delivery");
    }

    // 4. Create delivery entity
    Delivery delivery = deliveryDtosMapping.toEntity(dto);

    delivery.setShipment(shipment);

    LocalDateTime deliveryTime = LocalDateTime.now();

    delivery.setDeliveredAt(deliveryTime);

    // 5. Update shipment status
    shipment.setStatus(ShipmentStatus.DELIVERED);

    // 6. Create automatic tracking history
    Tracking tracking = new Tracking();

    tracking.setShipment(shipment);
    tracking.setStatus(ShipmentStatus.DELIVERED);

    tracking.setLocation(
            "Destination warehouse - "
            + shipment.getDestinationWarehouse().getCity());

    tracking.setDescription(
            "Shipment successfully delivered to "
            + delivery.getRecipientName());

    tracking.setOccurredAt(deliveryTime);

    // 7. Save all records
    shipmentRepository.save(shipment);

    Delivery savedDelivery = deliveryRepository.save(delivery);

    trackingRepository.save(tracking);

    return deliveryDtosMapping.toResponseDto(savedDelivery);
}

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryResponseDto> getAllDeliveries() {

        return deliveryRepository.findAll()
                .stream()
                .map(deliveryDtosMapping::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DeliveryResponseDto getDeliveryById(Long id) {

        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Delivery not found with ID: " + id));

        return deliveryDtosMapping.toResponseDto(delivery);
    }

    @Override
    @Transactional(readOnly = true)
    public DeliveryResponseDto getDeliveryByShipmentId(Long shipmentId) {

        Delivery delivery = deliveryRepository.findByShipment_Id(shipmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Delivery not found for shipment ID: " + shipmentId));

        return deliveryDtosMapping.toResponseDto(delivery);
    }
}

