package com.example.securityjwt.config;

import com.example.securityjwt.entity.User;
import com.example.securityjwt.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!userRepository.existsByUsername("admin")) {
                User admin = new User(
                        "admin",
                        passwordEncoder.encode("Admin@123"),
                        "ADMIN"
                );

                userRepository.save(admin);
            }

            if (!userRepository.existsByUsername("student")) {
                User student = new User(
                        "student",
                        passwordEncoder.encode("Student@123"),
                        "STUDENT"
                );

                userRepository.save(student);
            }
        };
    }
}