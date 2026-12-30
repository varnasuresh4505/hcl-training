package com.example.jwtauth.service;

import com.example.jwtauth.dto.AuthResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final TokenRevocationService revocationService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService,
                       TokenRevocationService revocationService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.revocationService = revocationService;
    }

    public AuthResponse login(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring(5))
                .findFirst().orElse("USER");
        return createTokenPair(username, role);
    }

    public AuthResponse refresh(String refreshToken) {
        Claims claims = jwtService.parseAndValidate(refreshToken);
        if (!"refresh".equals(claims.get("tokenType", String.class))) {
            throw new IllegalArgumentException("A refresh token is required");
        }
        String username = claims.getSubject();
        String tokenId = claims.getId();
        if (tokenId == null || !revocationService.isActive(tokenId, username)) {
            throw new IllegalArgumentException("Refresh token is invalid or revoked");
        }

        revocationService.revoke(tokenId);
        String role = claims.get("role", String.class);
        return createTokenPair(username, role);
    }

    public void logout(String refreshToken) {
        Claims claims = jwtService.parseAndValidate(refreshToken);
        if (!"refresh".equals(claims.get("tokenType", String.class))) {
            throw new IllegalArgumentException("A refresh token is required");
        }
        String tokenId = claims.getId();
        String username = claims.getSubject();
        if (tokenId == null || !revocationService.isActive(tokenId, username)) {
            throw new IllegalArgumentException("Refresh token is invalid or already revoked");
        }
        revocationService.revoke(tokenId);
    }

    private AuthResponse createTokenPair(String username, String role) {
        String accessToken = jwtService.generateAccessToken(username, role);
        String refreshToken = jwtService.generateRefreshToken(username, role);
        Claims refreshClaims = jwtService.parseAndValidate(refreshToken);
        revocationService.register(refreshClaims.getId(), username);
        return new AuthResponse("Bearer", accessToken, refreshToken,
                jwtService.getAccessExpirationSeconds(), jwtService.getRefreshExpirationSeconds(),
                username, role);
    }
}
