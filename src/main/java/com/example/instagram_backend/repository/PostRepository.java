package com.example.instagram_backend.repository;

import com.example.instagram_backend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findAllByOrderByCreatedAtDesc();

    @Query("""
    SELECT p
    FROM Post p
    JOIN FETCH p.user
    ORDER BY p.createdAt DESC
""")
    List<Post> findFeedPosts();
}
