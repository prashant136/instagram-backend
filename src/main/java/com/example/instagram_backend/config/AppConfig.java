package com.example.instagram_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AppConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

/*
    Intuition -

    When Spring Boot starts, it scans your project.
    If it sees @Configuration, Spring says: “Okay, this class contains instructions to create objects that I should manage.”

    Without @Configuration, Spring would treat this class like a normal Java class and ignore any @Bean methods inside it.

    In simple words -

    @Configuration = “Hey Spring, look inside this class for beans.”
 */