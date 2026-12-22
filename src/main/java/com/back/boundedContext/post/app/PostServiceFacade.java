package com.back.boundedContext.post.app;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.out.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostServiceFacade {
    private final PostRepository postRepository;
    private final PostWriteUseCase postWriteUseCase;

    public long count() {
        return postRepository.count();
    }

    @Transactional
    public Post write(Member author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
    }
}