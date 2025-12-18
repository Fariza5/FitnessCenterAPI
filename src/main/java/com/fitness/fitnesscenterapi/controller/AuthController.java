package com.fitness.fitnesscenterapi.controller;

import com.fitness.fitnesscenterapi.model.User;
import com.fitness.fitnesscenterapi.repository.UserRepository;
import com.fitness.fitnesscenterapi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/test")
    public String test() {
        return "✅ Auth Controller is working!";
    }

    // REGISTER (existing)
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String username = request.get("username");
            String email = request.get("email");
            String password = request.get("password");
            String role = request.getOrDefault("role", "MEMBER");

            var user = authService.register(username, email, password, role);

            response.put("success", true);
            response.put("message", "User registered successfully");
            response.put("user", user);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // NEW: LOGIN endpoint
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credentials) {
        Map<String, Object> response = new HashMap<>();

        String email = credentials.get("email");
        String password = credentials.get("password");

        if (email == null || password == null) {
            response.put("success", false);
            response.put("message", "Email and password are required");
            return response;
        }

        // Find user by email (simplified - no password check for now)
        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            response.put("success", false);
            response.put("message", "User not found");
            return response;
        }

        // Simple password check (in real app, use password encoder)
        if (!user.getPassword().equals(password)) {
            response.put("success", false);
            response.put("message", "Invalid password");
            return response;
        }

        // Update last login time
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        response.put("success", true);
        response.put("message", "Login successful");
        response.put("user", Map.of(
                "id", user.getId(),
                "username", user.getUsername(),
                "email", user.getEmail(),
                "role", user.getRole(),
                "lastLogin", user.getLastLogin()
        ));

        return response;
    }
}