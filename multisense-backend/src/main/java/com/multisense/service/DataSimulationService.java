package com.multisense.service;

import com.multisense.model.DataReading;
import com.multisense.model.Device;
import com.multisense.repository.DataReadingRepository;
import com.multisense.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class DataSimulationService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private DataReadingRepository dataReadingRepository;

    private final Random random = new Random();

    // Run every 5 seconds
    @Scheduled(fixedRate = 5000)
    public void generateReadings() {
        List<Device> onlineDevices = deviceRepository.findByStatus("ONLINE");

        for (Device device : onlineDevices) {
            createRandomReading(device);
        }
    }

    private void createRandomReading(Device device) {
        DataReading reading = new DataReading();
        reading.setDeviceId(device.getId());

        // Simulate different types of readings based on device type or random
        if ("TypeA".equalsIgnoreCase(device.getType())) {
            reading.setReadingType("Voltage");
            reading.setValue(220.0 + (random.nextDouble() * 10 - 5)); // 215 - 225
            reading.setUnit("V");
        } else {
            reading.setReadingType("Temperature");
            reading.setValue(25.0 + (random.nextDouble() * 5)); // 25 - 30
            reading.setUnit("C");
        }

        dataReadingRepository.save(reading);
        // System.out.println("Generated reading for " + device.getName());
    }
}
