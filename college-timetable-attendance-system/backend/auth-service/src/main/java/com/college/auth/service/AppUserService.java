package com.college.auth.service;

import com.college.auth.dto.UserDetailsResponse;
import com.college.auth.entity.AppUser;
import com.college.auth.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;
import java.util.Set;

@Service
public class AppUserService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AppUserService(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public Optional<AppUser> getUserByEmail(String email) {
        return appUserRepository.findByEmail(email);
    }

    public UserDetailsResponse getUserDetailsById(Long userId) {

        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        return new UserDetailsResponse(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }

    public AppUser registerUser(AppUser user) {

        String email = user.getEmail().trim().toLowerCase(Locale.ROOT);

        if (appUserRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }

        String role = user.getRole().trim().toUpperCase(Locale.ROOT);

        Set<String> allowedRoles = Set.of(
                "ADMIN", "HOD", "FACULTY", "STUDENT"
        );

        if (!allowedRoles.contains(role)) {
            throw new IllegalArgumentException("Invalid user role");
        }

        user.setEmail(email);
        user.setRole(role);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return appUserRepository.save(user);
    }

    public String loginUser(String email, String password) {

        AppUser user = appUserRepository.findByEmail(
                email.trim().toLowerCase(Locale.ROOT)
        ).orElseThrow(() ->
                new IllegalArgumentException("Invalid email or password"));

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new IllegalArgumentException("Account is inactive");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return jwtService.generateToken(
                user.getEmail(),
                user.getRole(),
                user.getUserId()
        );
    }
}
