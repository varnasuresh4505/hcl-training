package com.example.jwtauth.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenRevocationService {
    // In-memory allow-list for refresh token IDs. Restarting the app clears this demo store.
    private final ConcurrentHashMap<String, String> activeRefreshTokens = new ConcurrentHashMap<>();

    public void register(String tokenId, String username) {
        activeRefreshTokens.put(tokenId, username);
    }

    public boolean isActive(String tokenId, String username) {
        return username.equals(activeRefreshTokens.get(tokenId));
    }

    public void revoke(String tokenId) {
        activeRefreshTokens.remove(tokenId);
    }
}
