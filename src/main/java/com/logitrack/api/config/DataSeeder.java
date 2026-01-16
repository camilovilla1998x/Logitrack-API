package com.logitrack.api.config;

import com.logitrack.api.entity.Shipment;
import com.logitrack.api.entity.ShipmentStatus;
import com.logitrack.api.repository.ShipmentRepository;
import com.logitrack.api.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ShipmentRepository shipmentRepository;


    @Override
    public void run(String... args) throws Exception {

        // Solo insertamos datos si la tabla está vacía
        if (shipmentRepository.count() == 0) {

            Shipment envio1 = Shipment.builder()
                    .description("Laptop Gamer - Entrega Urgente")
                    .sender("Tienda Tech")
                    .recipient("Juan Perez")
                    .price(new BigDecimal("1500.00"))
                    .status(ShipmentStatus.PENDING)
                    .build(); // La fecha se pone sola por el @PrePersist

            Shipment envio2 = Shipment.builder()
                    .description("Documentos Legales")
                    .sender("Bufete Abogados")
                    .recipient("Corte Suprema")
                    .price(new BigDecimal("25.50"))
                    .status(ShipmentStatus.IN_TRANSIT)
                    .build();

            Shipment envio3 = Shipment.builder()
                    .description("Mueble de Sala")
                    .sender("IKEA")
                    .recipient("Maria Gomez")
                    .price(new BigDecimal("300.00"))
                    .status(ShipmentStatus.DELIVERED)
                    .build();

            shipmentRepository.saveAll(Arrays.asList(envio1, envio2, envio3));
        }
    }
}
