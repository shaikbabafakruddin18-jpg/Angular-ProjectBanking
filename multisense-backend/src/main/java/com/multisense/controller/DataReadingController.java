package com.multisense.controller;

import com.multisense.model.DataReading;
import com.multisense.repository.DataReadingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class DataReadingController {

    @Autowired
    private DataReadingRepository dataReadingRepository;

    @GetMapping("/device/{deviceId}")
    public List<DataReading> getReadingsByDevice(@PathVariable Long deviceId) {
        // In a real app, we would limit this to the last N readings
        return dataReadingRepository.findByDeviceId(deviceId);
    }
}
