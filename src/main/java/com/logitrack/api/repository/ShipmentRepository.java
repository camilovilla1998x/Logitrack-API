package com.logitrack.api.repository;

import com.logitrack.api.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository  extends JpaRepository<Shipment, Long> {
}
