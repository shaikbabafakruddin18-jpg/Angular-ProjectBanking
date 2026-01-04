package com.multisense.data.client;

import com.multisense.data.dto.DeviceDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "DEVICE-SERVICE")
public interface DeviceClient {
    @GetMapping("/api/devices")
    List<DeviceDTO> getAllDevices();
}
