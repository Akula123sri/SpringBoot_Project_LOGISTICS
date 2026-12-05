package com.Logistics.Dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShipmentRequestDto {

    @NotBlank(message = "Tracking number is required")
    @Size(max = 100)
    private String trackingNumber;

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Origin warehouse ID is required")
    private Long originWarehouseId;

    @NotNull(message = "Destination warehouse ID is required")
    private Long destinationWarehouseId;
}