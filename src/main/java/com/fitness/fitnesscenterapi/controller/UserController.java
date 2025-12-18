package com.fitness.fitnesscenterapi.controller;

import com.fitness.fitnesscenterapi.model.User;
import com.fitness.fitnesscenterapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 1. GET all users
    @GetMapping("")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 2. GET user by ID
    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            response.put("success", false);
            response.put("message", "User not found");
            return response;
        }

        response.put("success", true);
        response.put("user", user);
        return response;
    }

    // 3. UPDATE user
    @PutMapping("/{id}")
    public Map<String, Object> updateUser(@PathVariable Long id, @RequestBody Map<String, String> updates) {
        Map<String, Object> response = new HashMap<>();

        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            response.put("success", false);
            response.put("message", "User not found");
            return response;
        }

        // Update fields if provided
        if (updates.containsKey("username")) {
            user.setUsername(updates.get("username"));
        }
        if (updates.containsKey("email")) {
            user.setEmail(updates.get("email"));
        }
        if (updates.containsKey("role")) {
            user.setRole(updates.get("role"));
        }

        userRepository.save(user);

        response.put("success", true);
        response.put("message", "User updated successfully");
        response.put("user", user);
        return response;
    }

    // 4. DELETE user
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        if (!userRepository.existsById(id)) {
            response.put("success", false);
            response.put("message", "User not found");
            return response;
        }

        userRepository.deleteById(id);

        response.put("success", true);
        response.put("message", "User deleted successfully");
        return response;
    }

    // 5. GET users by role (for admin)
    @GetMapping("/role/{role}")
    public List<User> getUsersByRole(@PathVariable String role) {
        // This is simplified - in real app you would query by role
        List<User> allUsers = userRepository.findAll();
        return allUsers.stream()
                .filter(user -> user.getRole().equalsIgnoreCase(role))
                .toList();
    }
}