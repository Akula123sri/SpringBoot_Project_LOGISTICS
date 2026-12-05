package com.Logistics.Dtos;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShipmentItemResponseDto {

    private Long id;

    private Long shipmentId;
    private String trackingNumber;

    private Long productId;
    private String productName;
    private String sku;

    private Integer quantity;

    private BigDecimal unitPrice;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}