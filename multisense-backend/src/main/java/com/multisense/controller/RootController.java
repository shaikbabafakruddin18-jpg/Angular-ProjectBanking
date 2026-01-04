package com.multisense.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

    @GetMapping("/")
    public String root() {
        return "<h1>Multisense Backend is Running</h1><p>API is available at <a href='/api/devices'>/api/devices</a></p><p>Frontend is available at <a href='http://localhost:4200'>http://localhost:4200</a></p>";
    }
}
