package com.Logistics.Dtos;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class WareHouseResponseDto {

    private Long id;
    private String warehouseCode;
    private String name;
    private String address;
    private String city;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

