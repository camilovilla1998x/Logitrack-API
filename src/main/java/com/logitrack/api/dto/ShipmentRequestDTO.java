package com.logitrack.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ShipmentRequestDTO {

    @NotBlank(message = "La descripción no puede estar vacía")
    private String description;

    @NotBlank(message = "El remitente es obligatorio")
    private String sender;

    @NotBlank(message = "El destinatario es obligatorio")
    private String recipient;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    private BigDecimal price;

}
