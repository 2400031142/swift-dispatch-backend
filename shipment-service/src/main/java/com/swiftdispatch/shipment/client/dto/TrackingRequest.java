package com.swiftdispatch.shipment.client.dto;

public class TrackingRequest {

    private Long shipmentId;

    private String location;

    private String status;

    public TrackingRequest() {
    }

    public TrackingRequest(
            Long shipmentId,
            String location,
            String status) {

        this.shipmentId = shipmentId;
        this.location = location;
        this.status = status;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}