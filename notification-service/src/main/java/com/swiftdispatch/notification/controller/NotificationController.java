package com.swiftdispatch.notification.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiftdispatch.notification.entity.Notification;
import com.swiftdispatch.notification.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public Notification sendNotification(
            @RequestBody Notification notification) {

        return notificationService.sendNotification(notification);
    }

    @GetMapping("/shipment/{shipmentId}")
    public List<Notification> getNotifications(
            @PathVariable Long shipmentId) {

        return notificationService.getNotifications(shipmentId);
    }
}