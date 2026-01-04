package com.multisense.data.service;

import com.multisense.data.client.DeviceClient;
import com.multisense.data.dto.DeviceDTO;
import com.multisense.data.model.DataReading;
import com.multisense.data.repository.DataReadingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class SimulationService {

    @Autowired
    private DeviceClient deviceClient;

    @Autowired
    private DataReadingRepository dataReadingRepository;

    private final Random random = new Random();

    @Scheduled(fixedRate = 5000)
    public void generateReadings() {
        // Fetch devices from Device Service via Feign
        try {
            List<DeviceDTO> devices = deviceClient.getAllDevices();

            for (DeviceDTO device : devices) {
                if ("ONLINE".equals(device.getStatus())) {
                    createRandomReading(device);
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to fetch devices: " + e.getMessage());
        }
    }

    private void createRandomReading(DeviceDTO device) {
        DataReading reading = new DataReading();
        reading.setDeviceId(device.getId());

        if ("TypeA".equalsIgnoreCase(device.getType())) {
            reading.setReadingType("Voltage");
            reading.setValue(220.0 + (random.nextDouble() * 10 - 5));
            reading.setUnit("V");
        } else {
            reading.setReadingType("Temperature");
            reading.setValue(25.0 + (random.nextDouble() * 5));
            reading.setUnit("C");
        }

        dataReadingRepository.save(reading);
    }
}
