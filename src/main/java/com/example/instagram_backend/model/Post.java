package com.example.instagram_backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // post owner
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String postPic;           // image URL
    private String description;

    private int likesCount;
    private int commentsCount;
    private int savesCount;

    private Instant createdAt = Instant.now();
}

// 🧠 Why ManyToOne ?
// One user → many posts