package com.logitrack.api.dto.mapper;

import com.logitrack.api.dto.ShipmentRequestDTO;
import com.logitrack.api.dto.ShipmentResponseDTO;
import com.logitrack.api.entity.Shipment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING) // Esto permite inyectarlo con @Autowired
public interface ShipmentMapper {

    //Convierte de Entidad a DTO (para responder)
    //Ignoramos ID, status y fecha porque se generan automaticos
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    Shipment toEntity(ShipmentRequestDTO dto);

    //Convierte de Entidad a DTO (para responder)
    ShipmentResponseDTO toDTO(Shipment entity);

    @Mapping(target = "id", ignore = true) // Protegemos el ID
    @Mapping(target = "status", ignore = true) // Protegemos el estado
    @Mapping(target = "creationDate", ignore = true) // Protegemos la fecha
    void updateEntityFromDto(ShipmentRequestDTO dto, @MappingTarget Shipment entity); //-> @MappingTarget le dice a MapStruct: "No crees uno nuevo, toma este objeto entity y actualízale solo los campos que vienen en el dto"

}
