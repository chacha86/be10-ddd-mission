package com.back.boundedContext.post.app;

import com.back.boundedContext.member.domain.entity.Member;
import com.back.boundedContext.post.domain.entity.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostFacade {

    private final PostWriteUseCase postWriteUseCase;

    public Post write(Member author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    public long count() {
        return postWriteUseCase.count();
    }

    public Optional<Post> findById(int postId) {
        return postWriteUseCase.findById(postId);
    }
}
