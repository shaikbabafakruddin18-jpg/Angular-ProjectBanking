package com.multisense.data.controller;

import com.multisense.data.model.DataReading;
import com.multisense.data.repository.DataReadingRepository;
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
        return dataReadingRepository.findByDeviceId(deviceId);
    }
}
