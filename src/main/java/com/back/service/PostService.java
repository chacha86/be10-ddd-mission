package com.back.service;

import com.back.entity.Member;
import com.back.entity.Post;
import com.back.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public Post write(Member author, String title, String content) {

        Post post = new Post(author, title, content);
        author.increaseActivityScore(3);

        return postRepository.save(post);
    }

    public long count() {

        return postRepository.count();
    }

    public List<Post> findAll() {
        return postRepository.findAll(Sort.by("id"));
    }
}
