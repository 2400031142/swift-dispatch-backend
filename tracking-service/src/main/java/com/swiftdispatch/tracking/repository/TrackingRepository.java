package com.swiftdispatch.tracking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swiftdispatch.tracking.entity.Tracking;

public interface TrackingRepository extends JpaRepository<Tracking, Long> {

    List<Tracking> findAllByShipmentIdOrderByUpdatedAtDesc(Long shipmentId);
}