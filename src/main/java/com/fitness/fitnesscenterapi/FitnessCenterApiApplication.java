package com.fitness.fitnesscenterapi;  // Check this matches your structure

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController  // ← ADD THIS
public class FitnessCenterApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FitnessCenterApiApplication.class, args);
    }

    @GetMapping("/")  // Root URL
    public String home() {
        return "🏋️ Fitness Center API RUNNING - NO SECURITY";
    }

    @GetMapping("/health")
    public String health() {
        return "Server is healthy! Time: " + java.time.LocalDateTime.now();
    }

    @GetMapping("/test")
    public String test() {
        return "Test endpoint working!";
    }
}