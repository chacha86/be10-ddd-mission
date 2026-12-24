package com.back.boundedContext.post.out.repository;

import com.back.boundedContext.post.domain.Post;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Integer> {

    @EntityGraph("Post.withAuthor")
    List<Post> findAll();

    @EntityGraph("Post.withAuthor")
    Optional<Post> findPostAndAuthorById(int postId);
}
