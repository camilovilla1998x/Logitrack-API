package com.logitrack.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.logitrack.api.dto.ShipmentRequestDTO;
import com.logitrack.api.repository.ShipmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

// --- SECCIÓN DE IMPORTS CLAVE (NO LOS BORRES) ---
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath; // Asegúrate que sea este
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.hasSize;
// ------------------------------------------------


@SpringBootTest(properties = {
        "springdoc.api-docs.enabled=false",
        "springdoc.swagger-ui.enabled=false"
})
@AutoConfigureMockMvc
@Transactional
class ShipmentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void cleanDatabase() {
        // Limpiamos la BD para que el DataSeeder no interfiera con el conteo
        shipmentRepository.deleteAll();
    }

    @Test
    void shouldCreateShipmentSuccessfully() throws Exception {
        // 1. Arrange
        ShipmentRequestDTO request = new ShipmentRequestDTO();
        request.setDescription("Test Package");
        request.setPrice(BigDecimal.valueOf(100.50));
        request.setSender("Test Sender");
        request.setRecipient("Test Recipient");

        // 2. Act & Assert
        mockMvc.perform(post("/api/shipments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                // Usamos 'is' de Hamcrest que es más compatible
                .andExpect(jsonPath("$.description", is("Test Package")))
                .andExpect(jsonPath("$.status", is("PENDING")));
    }

    @Test
    void shouldReturn400_WhenDataIsInvalid() throws Exception {
        ShipmentRequestDTO request = new ShipmentRequestDTO();
        request.setPrice(BigDecimal.valueOf(-10)); // Precio inválido

        mockMvc.perform(post("/api/shipments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
        // Opcional: Si quieres validar el mensaje específico descomenta esto:
        // .andExpect(jsonPath("$.error", is("Validación fallida")));
    }

    @Test
    void shouldGetAllShipments() throws Exception {
        // 1. Arrange: Creamos un envío limpio
        ShipmentRequestDTO request = new ShipmentRequestDTO();
        request.setDescription("Shipment 1");
        request.setPrice(BigDecimal.valueOf(50));
        request.setSender("Sender");
        request.setRecipient("Recipient");

        // Lo insertamos via API
        mockMvc.perform(post("/api/shipments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());

        // 2. Act & Assert: Obtenemos la lista
        mockMvc.perform(get("/api/shipments"))
                .andExpect(status().isOk())
                // Esperamos 1 porque borramos todo en el @BeforeEach e insertamos 1 arriba
                .andExpect(jsonPath("$", hasSize(1)));
    }
}