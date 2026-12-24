package com.back.boundedContext.post.app.support;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.repository.PostMemberRepository;
import com.back.boundedContext.post.out.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PostSupport {

    private final PostRepository postRepository;
    private final PostMemberRepository postMemberRepository;

    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
    }

    public long count() {
        return postRepository.count();
    }

    public Optional<PostMember> findByUsername(String username) {
        return postMemberRepository.findByUsername(username);
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Optional<Post> findPostAndAuthorById(int postId) {
        return postRepository.findPostAndAuthorById(postId);
    }
}
