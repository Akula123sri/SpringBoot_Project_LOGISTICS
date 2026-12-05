package com.Logistics.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "shipment_items")
@Getter
@Setter
@NoArgsConstructor
public class ShipmentItem extends BaseEntity_Auditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


@NotNull(message = "Shipment is required")
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "shipment_id", nullable = false)
private Shipment shipment;

@NotNull(message = "Product is required")
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "product_id", nullable = false)
private Product product;

@NotNull(message = "Quantity is required")
@Positive(message = "Shipment quantity must be greater than zero")
@Column(nullable = false)
private Integer quantity;

@NotNull(message = "Unit price is required")
@DecimalMin(value = "0.01")
private BigDecimal unitPrice;

}

