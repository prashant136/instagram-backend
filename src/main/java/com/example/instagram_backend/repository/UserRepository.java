package com.example.instagram_backend.repository;

import com.example.instagram_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}

/*
1️⃣ What is Optional<User>?
    Optional<T> is a container that may or may not hold a value.
    Think of it like: “There might be a User, or there might be nothing”

    User findByEmail(String email); -> What happens if email does not exist in DB?
        👉 It returns null

    User user = userRepository.findByEmail(email);
    user.getPassword();  // 💥 NullPointerException

    proper way -
    Optional<User> userOptional = userRepository.findByEmail(email);

 */