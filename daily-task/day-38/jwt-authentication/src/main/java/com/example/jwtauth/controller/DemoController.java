package com.example.jwtauth.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DemoController {
    @GetMapping("/api/secure/profile")
    public Map<String, Object> profile(Authentication authentication) {
        return Map.of("message", "You accessed a protected endpoint",
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities());
    }

    @GetMapping("/api/admin/dashboard")
    public Map<String, String> adminDashboard(Authentication authentication) {
        return Map.of("message", "Welcome to the admin dashboard",
                "username", authentication.getName());
    }

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("application", "Day 38 JWT Authentication API", "status", "running");
    }
}
