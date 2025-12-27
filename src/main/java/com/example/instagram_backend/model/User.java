package com.example.instagram_backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String username;

    private String password;

    // Instagram profile fields
    private String profilePic;   // image URL
    private String bio;

    private int postsCount;
    private int followersCount;
    private int followingCount;

    private Instant createdAt = Instant.now();
}

/*
    1️⃣ @Entity — “This class maps to a database table”

    👉 Tells JPA / Hibernate: This Java class is not just a normal object — it represents a row in a database table.

    Once you add @Entity:
        Hibernate starts tracking this class

        Objects of User can be:
            saved
            updated
            deleted
            fetched from DB

    2️⃣ @Table(name = "users") — “Use this table name”

    3️⃣ @Column(unique = true, nullable = false) — “Column rules”
 */