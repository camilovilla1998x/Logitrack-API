package com.logitrack.api.service;


import com.logitrack.api.dto.ShipmentRequestDTO;
import com.logitrack.api.dto.ShipmentResponseDTO;
import com.logitrack.api.entity.Shipment;

import java.util.List;

public interface ShipmentService {

    //Crear
    ShipmentResponseDTO createShipment(ShipmentRequestDTO request);

    //Obtener por id
    ShipmentResponseDTO getShipmentById(Long id);

    //Obtener todos
    List<ShipmentResponseDTO> getAllShipments();

    //Actualizar por id
    ShipmentResponseDTO updateShipment(Long id, ShipmentRequestDTO request);

    //Eliminar
    void deleteShipment(Long id);

}
