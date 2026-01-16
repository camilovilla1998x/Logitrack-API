package com.logitrack.api.service;

import com.logitrack.api.dto.ShipmentRequestDTO;
import com.logitrack.api.dto.ShipmentResponseDTO;
import com.logitrack.api.dto.mapper.ShipmentMapper;
import com.logitrack.api.entity.Shipment;
import com.logitrack.api.exception.ShipmentNotFoundException;
import com.logitrack.api.repository.ShipmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShipmentServiceImpl implements ShipmentService {



    private final ShipmentRepository shipmentRepository;
    private final ShipmentMapper shipmentMapper;

    public ShipmentServiceImpl(ShipmentRepository shipmentRepository, ShipmentMapper shipmentMapper) {
        this.shipmentRepository = shipmentRepository;
        this.shipmentMapper = shipmentMapper;
    }



    @Override
    @Transactional //nueva practica: Asegura que toda operación sea atomica -> util para hacer rollbacks contra errores
    public ShipmentResponseDTO createShipment(ShipmentRequestDTO request) {
        //Convierto DTO a Entidad
        Shipment shipment = shipmentMapper.toEntity(request);

        // 2. Guardar en BD
        Shipment savedShipment = shipmentRepository.save(shipment);

        //3. Convertidr Entidad guardada a DTO de respuesta
        return shipmentMapper.toDTO(savedShipment);


    }

    @Override
    @Transactional(readOnly = true) //Optimiza el rendimiento para solo lectura
    public ShipmentResponseDTO getShipmentById(Long id) {

        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow( () -> new ShipmentNotFoundException("Shipment not found with id " + id));

        return shipmentMapper.toDTO(shipment);

    }

    @Override
    @Transactional (readOnly = true)
    public List<ShipmentResponseDTO> getAllShipments() {
        return shipmentRepository.findAll()
                .stream()
                .map(shipmentMapper::toDTO)
                .toList();
    }

    @Override
    @Transactional
    public ShipmentResponseDTO updateShipment(Long id, ShipmentRequestDTO request) {
        Shipment existingShipment = shipmentRepository.findById(id)
                .orElseThrow( () -> new ShipmentNotFoundException("Shipment not found with id " + id));

        //Actualizacion automatica con MapStruct (adiós a los setters manuales)
        shipmentMapper.updateEntityFromDto(request, existingShipment);

        Shipment updatedShipment = shipmentRepository.save(existingShipment);
        return shipmentMapper.toDTO(updatedShipment);


    }

    @Override
    @Transactional
    public void deleteShipment(Long id) {
        Shipment existingShipment = shipmentRepository.findById(id)
                .orElseThrow( () -> new ShipmentNotFoundException("Note not found wiht id " + id));

        shipmentRepository.delete(existingShipment);

    }
}
