package com.swiftdispatch.tracking.client.dto;

public class NotificationRequest {

    private Long shipmentId;

    private String recipient;

    private String message;

    public NotificationRequest() {
    }

    public NotificationRequest(
            Long shipmentId,
            String recipient,
            String message) {

        this.shipmentId = shipmentId;
        this.recipient = recipient;
        this.message = message;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}