package com.example.instagram_backend.config;

import com.example.instagram_backend.model.Post;
import com.example.instagram_backend.model.User;
import com.example.instagram_backend.repository.PostRepository;
import com.example.instagram_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            UserRepository userRepository,
            PostRepository postRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            if (userRepository.findByEmail("alice@gmail.com").isPresent()) {
                return; // data already exists → do nothing
            }

            User user1 = new User();
            user1.setEmail("alice@gmail.com");
            user1.setUsername("alice");
            user1.setPassword(passwordEncoder.encode("123456"));
            user1.setBio("Traveller 🌍");
            user1.setProfilePic("alice_pic.jpg");

            User user2 = new User();
            user2.setEmail("bob@gmail.com");
            user2.setUsername("bob");
            user2.setPassword(passwordEncoder.encode("123456"));
            user2.setBio("Food lover 🍕");
            user2.setProfilePic("bob_pic.jpg");

            userRepository.save(user1);
            userRepository.save(user2);

            Post post1 = new Post();
            post1.setUser(user1);
            post1.setPostPic("post1.jpg");
            post1.setDescription("Sunset vibes 🌅");

            Post post2 = new Post();
            post2.setUser(user2);
            post2.setPostPic("post2.jpg");
            post2.setDescription("Best pizza in town 🍕");

            postRepository.save(post1);
            postRepository.save(post2);
        };
    }
}
