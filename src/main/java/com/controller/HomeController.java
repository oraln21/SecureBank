package com.securebank.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "application", "SecureBank",
            "version", "0.1.0",
            "status", "running",
            "message", "Welcome to SecureBank API",
            "environment", "Banking Simulation"
        );
    }
}
