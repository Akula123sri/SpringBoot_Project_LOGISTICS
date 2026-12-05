package com.Logistics.Dtos;

import java.time.LocalDateTime;

import com.Logistics.Enums.ShipmentStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrackingRequestDto {

    @NotNull(message = "Shipment ID is required")
    private Long shipmentId;

    @NotNull(message = "Tracking status is required")
    private ShipmentStatus status;

    @NotBlank(message = "Location is required")
    @Size(max = 255)
    private String location;

    @NotBlank(message = "Description is required")
    private String description;

    private LocalDateTime occurredAt;
}

