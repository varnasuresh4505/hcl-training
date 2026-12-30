package com.example.books.config;

import com.example.books.model.AppUser;
import com.example.books.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserBootstrap {
    @Bean
    CommandLineRunner createConfiguredUsers(AppUserRepository repository, PasswordEncoder encoder,
            @Value("${app.bootstrap.admin.username:}") String adminUsername,
            @Value("${app.bootstrap.admin.password:}") String adminPassword,
            @Value("${app.bootstrap.user.username:}") String userUsername,
            @Value("${app.bootstrap.user.password:}") String userPassword) {
        return args -> {
            createIfConfigured(repository, encoder, adminUsername, adminPassword, "ADMIN");
            createIfConfigured(repository, encoder, userUsername, userPassword, "USER");
        };
    }

    private void createIfConfigured(AppUserRepository repository, PasswordEncoder encoder,
                                    String username, String rawPassword, String role) {
        if (username == null || username.isBlank() || rawPassword == null || rawPassword.isBlank()) return;
        if (!repository.existsByUsername(username)) {
            repository.save(new AppUser(username, encoder.encode(rawPassword), role));
            System.out.println("Created configured " + role + " account: " + username);
        }
    }
}
