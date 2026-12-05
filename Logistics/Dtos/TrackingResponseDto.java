package com.Logistics.Dtos;

import java.time.LocalDateTime;

import com.Logistics.Enums.ShipmentStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrackingResponseDto {

    private Long id;

    private Long shipmentId;

    private String trackingNumber;

    private ShipmentStatus status;

    private String location;

    private String description;

    private LocalDateTime occurredAt;

    private LocalDateTime createdAt;
}

