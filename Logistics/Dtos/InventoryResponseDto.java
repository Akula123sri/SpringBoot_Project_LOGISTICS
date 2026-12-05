package com.Logistics.Dtos;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryResponseDto {

    private Long id;

    private Long warehouseId;
    private String warehouseName;

    private Long productId;
    private String productName;
    private String sku;

    private Integer quantity;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

