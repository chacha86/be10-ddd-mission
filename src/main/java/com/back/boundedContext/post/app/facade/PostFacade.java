package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.query.PostQueryService;
import com.back.boundedContext.post.app.useCase.PostCommentWriteUseCase;
import com.back.boundedContext.post.app.useCase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostComment;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostFacade {

    private final PostWriteUseCase postWriteUseCase;
    private final PostCommentWriteUseCase postCommentWriteUseCase;
    private final PostQueryService postQueryService;

    @Transactional
    public RsData<Post> write(Member author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    @Transactional
    public PostComment writeComment(Post post, Member author, String content) {
        return postCommentWriteUseCase.writeComment(post, author, content);
    }

    public long count() {
        return postQueryService.count();
    }

    public List<Post> findAll() {
        return postQueryService.findAll();
    }
}
