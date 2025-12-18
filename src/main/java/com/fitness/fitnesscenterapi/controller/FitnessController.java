package com.fitness.fitnesscenterapi.controller;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fitness")
public class FitnessController {

    // In-memory storage for activity logs (for simplicity)
    private List<Map<String, Object>> activityLogs = new ArrayList<>();

    // 1. Check-in endpoint
    @PostMapping("/checkin")
    public Map<String, Object> checkIn(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        String userId = request.get("userId");
        if (userId == null) {
            response.put("success", false);
            response.put("message", "User ID is required");
            return response;
        }

        // Create activity log
        Map<String, Object> activity = new HashMap<>();
        activity.put("id", activityLogs.size() + 1);
        activity.put("userId", userId);
        activity.put("checkInTime", LocalDateTime.now().toString());
        activity.put("checkOutTime", null);
        activity.put("status", "CHECKED_IN");

        activityLogs.add(activity);

        response.put("success", true);
        response.put("message", "Checked in successfully");
        response.put("activity", activity);
        return response;
    }

    // 2. Check-out endpoint
    @PostMapping("/checkout")
    public Map<String, Object> checkOut(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        String userId = request.get("userId");
        if (userId == null) {
            response.put("success", false);
            response.put("message", "User ID is required");
            return response;
        }

        // Find active check-in for this user
        Map<String, Object> activeActivity = null;
        for (Map<String, Object> activity : activityLogs) {
            if (activity.get("userId").equals(userId) &&
                    activity.get("checkOutTime") == null) {
                activeActivity = activity;
                break;
            }
        }

        if (activeActivity == null) {
            response.put("success", false);
            response.put("message", "No active check-in found for user");
            return response;
        }

        // Update check-out time
        activeActivity.put("checkOutTime", LocalDateTime.now().toString());
        activeActivity.put("status", "CHECKED_OUT");

        response.put("success", true);
        response.put("message", "Checked out successfully");
        response.put("activity", activeActivity);
        return response;
    }

    // 3. Get activity history for user
    @GetMapping("/activity/{userId}")
    public Map<String, Object> getActivityHistory(@PathVariable String userId) {
        Map<String, Object> response = new HashMap<>();

        List<Map<String, Object>> userActivities = new ArrayList<>();
        for (Map<String, Object> activity : activityLogs) {
            if (activity.get("userId").equals(userId)) {
                userActivities.add(activity);
            }
        }

        response.put("success", true);
        response.put("userId", userId);
        response.put("activities", userActivities);
        response.put("totalActivities", userActivities.size());
        return response;
    }

    // 4. Get all activities (for admin)
    @GetMapping("/activities")
    public Map<String, Object> getAllActivities() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("totalActivities", activityLogs.size());
        response.put("activities", activityLogs);
        return response;
    }
}