package com.Logistics.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import com.Logistics.Enums.ShipmentStatus;

@Entity
@Table(name = "tracking")
@Getter
@Setter
@NoArgsConstructor
public class Tracking extends BaseEntity_Auditing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


@NotNull(message = "Shipment is required")
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "shipment_id", nullable = false)
private Shipment shipment;

@NotNull(message = "Tracking status is required")
@Enumerated(EnumType.STRING)
private ShipmentStatus status;

@NotBlank(message = "Location is required")
private String location;

@NotBlank(message = "Description is required")
private String description;


private LocalDateTime occurredAt;
}
