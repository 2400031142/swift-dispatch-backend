package com.swiftdispatch.tracking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiftdispatch.tracking.entity.Tracking;
import com.swiftdispatch.tracking.service.TrackingService;

@RestController
@RequestMapping("/tracking")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @PostMapping
    public Tracking updateTracking(@RequestBody Tracking tracking) {
        return trackingService.updateTracking(tracking);
    }

    @GetMapping("/{shipmentId}")
    public List<Tracking> getTracking(@PathVariable Long shipmentId) {
        return trackingService.getTrackingByShipmentId(shipmentId);
    }
}