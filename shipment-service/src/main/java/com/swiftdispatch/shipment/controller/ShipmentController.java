package com.swiftdispatch.shipment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiftdispatch.shipment.entity.Shipment;
import com.swiftdispatch.shipment.service.ShipmentService;

@RestController
@RequestMapping("/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @PostMapping
    public Shipment createShipment(@RequestBody Shipment shipment) {

        return shipmentService.createShipment(shipment);
    }

    @GetMapping("/{id}")
    public Shipment getShipment(@PathVariable Long id) {

        return shipmentService.getShipment(id);
    }
}