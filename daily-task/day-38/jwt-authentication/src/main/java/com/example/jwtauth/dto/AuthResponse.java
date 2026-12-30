package com.example.jwtauth.dto;

public record AuthResponse(
        String tokenType,
        String accessToken,
        String refreshToken,
        long accessTokenExpiresInSeconds,
        long refreshTokenExpiresInSeconds,
        String username,
        String role
) {}
