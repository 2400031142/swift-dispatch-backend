package com.swiftdispatch.shipment.service;

import org.springframework.stereotype.Service;

import com.swiftdispatch.shipment.client.TrackingClient;
import com.swiftdispatch.shipment.client.dto.TrackingRequest;
import com.swiftdispatch.shipment.entity.Shipment;
import com.swiftdispatch.shipment.repository.ShipmentRepository;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    private final TrackingClient trackingClient;

    public ShipmentService(
            ShipmentRepository shipmentRepository,
            TrackingClient trackingClient) {

        this.shipmentRepository = shipmentRepository;
        this.trackingClient = trackingClient;
    }

    public Shipment createShipment(Shipment shipment) {

        shipment.setStatus("BOOKED");

        Shipment savedShipment =
                shipmentRepository.save(shipment);

        TrackingRequest trackingRequest =
                new TrackingRequest(
                        savedShipment.getId(),
                        savedShipment.getPickupAddress(),
                        "BOOKED"
                );

        trackingClient.createTracking(trackingRequest);

        return savedShipment;
    }

    public Shipment getShipment(Long id) {

        return shipmentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Shipment not found with id: " + id
                    )
                );
    }
}