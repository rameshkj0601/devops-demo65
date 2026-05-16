package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> home() {

        Map<String, String> response = new HashMap<>();

        response.put("application", "DevOps Demo 65");
        response.put("status", "Application Running Successfully");
        response.put("timestamp", LocalDateTime.now().toString());

        return response;
    }

    @GetMapping("/health")
    public Map<String, String> health() {

        Map<String, String> response = new HashMap<>();

        response.put("status", "UP");
        response.put("service", "Spring Boot CI/CD Demo");
        response.put("time", LocalDateTime.now().toString());

        return response;
    }
}
