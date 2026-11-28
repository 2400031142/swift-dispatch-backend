package com.swiftdispatch.tracking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.swiftdispatch.tracking.client.NotificationClient;
import com.swiftdispatch.tracking.client.dto.NotificationRequest;
import com.swiftdispatch.tracking.entity.Tracking;
import com.swiftdispatch.tracking.repository.TrackingRepository;

@Service
public class TrackingService {

    private final TrackingRepository trackingRepository;
    private final NotificationClient notificationClient;

    public TrackingService(
            TrackingRepository trackingRepository,
            NotificationClient notificationClient) {

        this.trackingRepository = trackingRepository;
        this.notificationClient = notificationClient;
    }

    public Tracking updateTracking(Tracking tracking) {

        tracking.setUpdatedAt(LocalDateTime.now());

        Tracking savedTracking = trackingRepository.save(tracking);

        NotificationRequest notificationRequest =
                new NotificationRequest(
                        savedTracking.getShipmentId(),
                        "customer@example.com",
                        "Shipment "
                                + savedTracking.getShipmentId()
                                + " is now "
                                + savedTracking.getStatus()
                                + " at "
                                + savedTracking.getLocation()
                );

        notificationClient.sendNotification(notificationRequest);

        return savedTracking;
    }

    public List<Tracking> getTrackingByShipmentId(Long shipmentId) {

        return trackingRepository
                .findAllByShipmentIdOrderByUpdatedAtDesc(shipmentId);
    }
}