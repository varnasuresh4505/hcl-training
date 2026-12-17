package com.college.auth.controller;

import com.college.auth.dto.LoginRequest;
import com.college.auth.dto.LoginResponse;
import com.college.auth.dto.RegisterRequest;
import com.college.auth.dto.UserDetailsResponse;
import com.college.auth.entity.AppUser;
import com.college.auth.service.AppUserService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AppUserService appUserService;

    public AuthController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        if (!"STUDENT".equalsIgnoreCase(request.getRole().trim())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "Public registration is allowed only for students"));
        }

        AppUser user = new AppUser();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole("STUDENT");

        AppUser savedUser = appUserService.registerUser(user);

        Map<String, Object> response = Map.of(
                "message", "Student registered successfully",
                "userId", savedUser.getUserId(),
                "fullName", savedUser.getFullName(),
                "email", savedUser.getEmail(),
                "role", savedUser.getRole()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @Valid @RequestBody LoginRequest request) {

        String token = appUserService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

        AppUser user = appUserService.getUserByEmail(
                request.getEmail().trim().toLowerCase()
        ).orElseThrow();

        LoginResponse response = new LoginResponse(
                "Login successful",
                token,
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(
            org.springframework.security.core.Authentication authentication) {

        AppUser user = appUserService.getUserByEmail(
                authentication.getName()
        ).orElseThrow();

        Map<String, Object> response = Map.of(
                "userId", user.getUserId(),
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserDetailsResponse> getUserDetails(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                appUserService.getUserDetailsById(userId)
        );
    }

    @GetMapping("/admin-test")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> adminTest() {
        return ResponseEntity.ok("Welcome Admin! Access granted.");
    }
}
