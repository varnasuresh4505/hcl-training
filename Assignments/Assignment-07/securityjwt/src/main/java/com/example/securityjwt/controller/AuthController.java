
package com.example.securityjwt.controller;

import com.example.securityjwt.dto.LoginRequest;
import com.example.securityjwt.dto.LoginResponse;
import com.example.securityjwt.dto.RegisterRequest;
import com.example.securityjwt.dto.RegisterResponse;
import com.example.securityjwt.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // User registration
    @PostMapping("/register")
    public RegisterResponse register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(
                request.getUsername(),
                request.getPassword()
        );
    }

    // User login
    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(
                request.getUsername(),
                request.getPassword()
        );
    }
}
