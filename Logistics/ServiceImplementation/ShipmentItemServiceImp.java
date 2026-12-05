package com.Logistics.ServiceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Logistics.DtoMapper.ShipmentItemDtosMapping;
import com.Logistics.Dtos.ShipmentItemRequestDto;
import com.Logistics.Dtos.ShipmentItemResponseDto;
import com.Logistics.Entities.Product;
import com.Logistics.Entities.Shipment;
import com.Logistics.Entities.ShipmentItem;
import com.Logistics.Exceptions.DuplicateResourceException;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.ProductRepository;
import com.Logistics.Repositories.ShipmentItemRepository;
import com.Logistics.Repositories.ShipmentRepository;
import com.Logistics.Services.ShipmentItemService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentItemServiceImp implements ShipmentItemService {

    private final ShipmentItemRepository shipmentItemRepository;
    private final ShipmentRepository shipmentRepository;
    private final ProductRepository productRepository;
    private final ShipmentItemDtosMapping shipmentItemMapping;

    // Create Shipment Item
    @Override
    public ShipmentItemResponseDto createShipmentItem(
            ShipmentItemRequestDto request) {

        if (shipmentItemRepository.existsByShipment_IdAndProduct_Id(
                request.getShipmentId(), request.getProductId())) {

            throw new DuplicateResourceException(
                    "This product already exists in the shipment"
            );
        }

        Shipment shipment = shipmentRepository.findById(request.getShipmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with ID: " + request.getShipmentId()
                ));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + request.getProductId()
                ));

        ShipmentItem shipmentItem = shipmentItemMapping.toEntity(request);

        shipmentItem.setShipment(shipment);
        shipmentItem.setProduct(product);

        // Store the current product price as a snapshot
        shipmentItem.setUnitPrice(product.getUnitPrice());

        ShipmentItem savedItem = shipmentItemRepository.save(shipmentItem);

        return shipmentItemMapping.toResponseDto(savedItem);
    }

    // Get Shipment Item by ID
    @Override
    @Transactional(readOnly = true)
    public ShipmentItemResponseDto getShipmentItemById(Long id) {

        ShipmentItem item = shipmentItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment item not found with ID: " + id
                ));

        return shipmentItemMapping.toResponseDto(item);
    }

    // Get All Shipment Items
    @Override
    @Transactional(readOnly = true)
    public List<ShipmentItemResponseDto> getAllShipmentItems() {

        return shipmentItemRepository.findAll()
                .stream()
                .map(shipmentItemMapping::toResponseDto)
                .toList();
    }

    // Get Items by Shipment ID
    @Override
    @Transactional(readOnly = true)
    public List<ShipmentItemResponseDto> getItemsByShipmentId(Long shipmentId) {

        if (!shipmentRepository.existsById(shipmentId)) {
            throw new ResourceNotFoundException(
                    "Shipment not found with ID: " + shipmentId
            );
        }

        return shipmentItemRepository.findByShipment_Id(shipmentId)
                .stream()
                .map(shipmentItemMapping::toResponseDto)
                .toList();
    }

    // Update Shipment Item
    @Override
    public ShipmentItemResponseDto updateShipmentItem(
            Long id, ShipmentItemRequestDto request) {

        ShipmentItem item = shipmentItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment item not found with ID: " + id
                ));

        if (shipmentItemRepository.existsByShipment_IdAndProduct_IdAndIdNot(
                request.getShipmentId(), request.getProductId(), id)) {

            throw new DuplicateResourceException(
                    "This product already exists in the shipment"
            );
        }

        Shipment shipment = shipmentRepository.findById(request.getShipmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with ID: " + request.getShipmentId()
                ));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + request.getProductId()
                ));

        // Preserve historical price if product is unchanged
        if (!item.getProduct().getId().equals(product.getId())) {
            item.setUnitPrice(product.getUnitPrice());
        }

        item.setShipment(shipment);
        item.setProduct(product);
        item.setQuantity(request.getQuantity());

        ShipmentItem updatedItem = shipmentItemRepository.save(item);

        return shipmentItemMapping.toResponseDto(updatedItem);
    }

    // Delete Shipment Item
    @Override
    public void deleteShipmentItem(Long id) {

        ShipmentItem item = shipmentItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment item not found with ID: " + id
                ));

        shipmentItemRepository.delete(item);
    }
}