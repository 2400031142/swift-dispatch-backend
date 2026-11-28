package com.swiftdispatch.shipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swiftdispatch.shipment.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

}