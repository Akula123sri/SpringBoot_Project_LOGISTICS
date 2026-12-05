package com.Logistics.Entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import com.Logistics.Enums.ShipmentStatus;

@Entity
@Table(name = "shipments")
@Getter
@Setter
@NoArgsConstructor
public class Shipment extends BaseEntity_Auditing{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


@NotBlank(message = "Tracking number is required")
@Column(nullable = false, unique = true)
private String trackingNumber;

@NotNull(message = "Customer is required")
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "customer_id", nullable = false)
private Customer customer;

@NotNull(message = "Origin warehouse is required")
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "origin_warehouse_id", nullable = false)
private Warehouse originWarehouse;

@NotNull(message = "Destination warehouse is required")
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "destination_warehouse_id", nullable = false)
private Warehouse destinationWarehouse;

@NotNull(message = "Shipment status is required")
@Enumerated(EnumType.STRING)
@Column(nullable = false)
private ShipmentStatus status = ShipmentStatus.CREATED;



    @OneToMany(
        mappedBy = "shipment",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<ShipmentItem> items = new ArrayList<>();

    @OneToMany(
        mappedBy = "shipment",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<Tracking> trackingHistory = new ArrayList<>();

    @OneToOne(mappedBy = "shipment")
    private Delivery delivery;

    
}

