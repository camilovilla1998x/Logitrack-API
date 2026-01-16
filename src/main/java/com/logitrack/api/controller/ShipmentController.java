package com.logitrack.api.controller;

import com.logitrack.api.dto.ShipmentRequestDTO;
import com.logitrack.api.dto.ShipmentResponseDTO;
import com.logitrack.api.service.ShipmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @Operation(summary = "Listar todos los envíos", description = "Devuelve una lista de todos los envíos registrados en el sistema.")
    @ApiResponse(responseCode = "200", description = "Lista recuperada exitosamente")
    @GetMapping
    public ResponseEntity<List<ShipmentResponseDTO>> getAllShipments() {
        return ResponseEntity.ok(shipmentService.getAllShipments());
    }

    @Operation(summary = "Obtener envío por ID", description = "Devuelve los detalles completos de un envío específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Envío encontrado"),
            @ApiResponse(responseCode = "404", description = "No se encontró un envío con ese ID", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<ShipmentResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(shipmentService.getShipmentById(id));
    }

    @Operation(summary = "Registrar un nuevo envío", description = "Crea un envío en estado PENDING y calcula los costos iniciales.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Envío creado exitosamente",
                    content = @Content(schema = @Schema(implementation = ShipmentResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos (ej. precio negativo, falta descripción)",
                    content = @Content)
    })
    @PostMapping
    public ResponseEntity<ShipmentResponseDTO>  createShipment(@Valid @RequestBody ShipmentRequestDTO request) {
        return new ResponseEntity<>(shipmentService.createShipment(request), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar información del envío", description = "Permite modificar datos del envío. El estado se actualiza automáticamente según la lógica de negocio.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Envío actualizado"),
            @ApiResponse(responseCode = "404", description = "ID de envío no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos en la actualización")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ShipmentResponseDTO> updateShipment(@Valid @RequestBody ShipmentRequestDTO request,
                                                              @PathVariable Long id) {
        return ResponseEntity.ok(shipmentService.updateShipment(id, request));
    }

    @Operation(summary = "Eliminar un envío", description = "Borra permanentemente un registro de envío de la base de datos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Eliminado correctamente (sin contenido)"),
            @ApiResponse(responseCode = "404", description = "El envío no existe")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(@PathVariable Long id) {
        shipmentService.deleteShipment(id);
        return ResponseEntity.noContent().build();
    }
}
