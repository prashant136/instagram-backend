package com.example.instagram_backend.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class PostFeedResponse {

    private Long postId;
    private String postPic;
    private String description;
    private int likesCount;
    private int commentsCount;
    private int savesCount;
    private Instant createdAt;

    // user info needed for feed
    private String username;
    private String profilePic;
}
