package com.example.instagram_backend.controller;

import com.example.instagram_backend.dto.LoginRequest;
import com.example.instagram_backend.model.User;
import com.example.instagram_backend.repository.UserRepository;
import com.example.instagram_backend.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /*
        Constructor Injection -
            What happens when app starts?
            Spring Boot starts, It scans your project

            Finds:
                @RestController → needs to create AuthController
                UserRepository → already created by Spring Data JPA
                PasswordEncoder → created from @Bean in AppConfig
                JwtUtil -> create from JwtUtil

            Spring says:
            “To create AuthController, I need these three objects.”
            Spring injects them automatically

            This is Dependency Injection (DI).
     */
    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/signup")
    public String signup(@RequestBody LoginRequest request) {

        User user = new User();
        user.setEmail(request.getEmail());
        user.setUsername(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return "User created";
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {

        Map<String, String> hashmap = new HashMap<String, String>();
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isPasswordCorrect =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!isPasswordCorrect) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        hashmap.put("accessToken", token);
        return hashmap;
    }
}
