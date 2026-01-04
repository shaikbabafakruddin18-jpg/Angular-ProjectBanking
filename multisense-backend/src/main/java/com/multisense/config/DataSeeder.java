package com.multisense.config;

import com.multisense.model.Device;
import com.multisense.model.User;
import com.multisense.repository.DeviceRepository;
import com.multisense.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        seedDevices();
        seedUsers();
    }

    private void seedDevices() {
        if (deviceRepository.count() == 0) {
            System.out.println("Seeding Devices...");

            Device d1 = new Device();
            d1.setName("SmartMeter-01");
            d1.setType("TypeA");
            d1.setStatus("ONLINE");
            d1.setIpAddress("192.168.1.101");
            d1.setConfiguration("{\"interval\": 5000}");
            deviceRepository.save(d1);

            Device d2 = new Device();
            d2.setName("SensorHub-X");
            d2.setType("TypeB");
            d2.setStatus("ONLINE");
            d2.setIpAddress("192.168.1.102");
            d2.setConfiguration("{\"threshold\": 25.5}");
            deviceRepository.save(d2);

            Device d3 = new Device();
            d3.setName("Legacy-Meter");
            d3.setType("TypeA");
            d3.setStatus("OFFLINE");
            d3.setIpAddress("192.168.1.103");
            deviceRepository.save(d3);
        }
    }

    private void seedUsers() {
        if (userRepository.count() == 0) {
            System.out.println("Seeding Users...");

            User admin = new User();
            admin.setUsername("admin");
            admin.setFullName("System Administrator");
            admin.setRole("ADMIN");
            admin.setPassword("admin123");
            userRepository.save(admin);

            User user = new User();
            user.setUsername("user");
            user.setFullName("Regular User");
            user.setRole("USER");
            user.setPassword("user123");
            userRepository.save(user);
        }
    }
}
