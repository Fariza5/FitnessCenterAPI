package com.fitness.fitnesscenterapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Test Controller!";
    }

    @GetMapping("/ping")
    public String ping() {
        return "Pong! Server is alive.";
    }
}