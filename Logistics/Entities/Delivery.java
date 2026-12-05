package com.Logistics.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "deliveries")
@Getter
@Setter
@NoArgsConstructor
public class Delivery extends BaseEntity_Auditing{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


@NotNull(message = "Shipment is required")
@OneToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "shipment_id", nullable = false, unique = true)
private Shipment shipment;

@NotBlank(message = "Recipient name is required")
private String recipientName;

// Optional: proof of delivery can be absent
private String proofOfDelivery;


    private LocalDateTime deliveredAt;

 
}

