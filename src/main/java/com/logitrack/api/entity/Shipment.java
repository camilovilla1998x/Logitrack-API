package com.logitrack.api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name = "shipments")
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String sender;

    @Column(nullable = false)
    private String recipient;

    @Column(nullable = false)
    private BigDecimal price;

    // Usaremos un Enum simple para controlar el flujo
    @Enumerated(EnumType.STRING)
    private ShipmentStatus status; // PENDIENTE, EN_RUTA, ENTREGADO

    @Column(nullable = false)
    @Setter(AccessLevel.NONE)
    private LocalDateTime creationDate;

    @PrePersist
    public void prePersist() {
        this.creationDate = LocalDateTime.now();
        if(this.status == null) this.status = ShipmentStatus.PENDING;
    }


}
