package com.Logistics.Dtos;

import java.time.LocalDateTime;

import com.Logistics.Enums.ShipmentStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShipmentResponseDto {

    private Long id;

    private String trackingNumber;

    private Long customerId;
    private String customerName;

    private Long originWarehouseId;
    private String originWarehouseName;

    private Long destinationWarehouseId;
    private String destinationWarehouseName;

    private ShipmentStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
