package com.logitrack.api.dto;

import com.logitrack.api.entity.ShipmentStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ShipmentResponseDTO {

    private Long id;
    private String description;
    private String sender;
    private String recipient;
    private BigDecimal price;
    private ShipmentStatus status;
    private LocalDateTime creationDate;

}
