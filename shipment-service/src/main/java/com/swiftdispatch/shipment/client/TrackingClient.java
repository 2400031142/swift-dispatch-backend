package com.swiftdispatch.shipment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.swiftdispatch.shipment.client.dto.TrackingRequest;

@FeignClient(name = "tracking-service")
public interface TrackingClient {

    @PostMapping("/tracking")
    void createTracking(@RequestBody TrackingRequest request);
}