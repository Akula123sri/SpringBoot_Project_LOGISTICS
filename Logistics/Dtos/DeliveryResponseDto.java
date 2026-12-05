package com.Logistics.Dtos;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryResponseDto {

    private Long id;

    private Long shipmentId;

    private String trackingNumber;

    private String recipientName;

    private String proofOfDelivery;

    private LocalDateTime deliveredAt;

    private LocalDateTime createdAt;
}

