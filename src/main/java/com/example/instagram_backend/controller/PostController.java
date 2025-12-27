package com.example.instagram_backend.controller;

import com.example.instagram_backend.dto.PostFeedResponse;
import com.example.instagram_backend.model.Post;
import com.example.instagram_backend.repository.PostRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostRepository postRepository;

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/feed")
    public List<PostFeedResponse> getFeed() {

        return postRepository.findFeedPosts()
                .stream()
                .map(post -> {
                    PostFeedResponse dto = new PostFeedResponse();
                    dto.setPostId(post.getId());
                    dto.setPostPic(post.getPostPic());
                    dto.setDescription(post.getDescription());
                    dto.setLikesCount(post.getLikesCount());
                    dto.setCommentsCount(post.getCommentsCount());
                    dto.setSavesCount(post.getSavesCount());
                    dto.setCreatedAt(post.getCreatedAt());

                    dto.setUsername(post.getUser().getUsername());
                    dto.setProfilePic(post.getUser().getProfilePic());

                    return dto;
                })
                .toList();
    }
}
