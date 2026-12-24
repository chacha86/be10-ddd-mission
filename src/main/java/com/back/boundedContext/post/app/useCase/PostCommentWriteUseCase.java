package com.back.boundedContext.post.app.useCase;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostComment;
import com.back.boundedContext.post.domain.PostMember;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.post.dto.post.CommentCreatedPayload;
import com.back.shared.post.event.CommentCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostCommentWriteUseCase {

    private final EventPublisher eventPublisher;

    @Transactional
    public PostComment writeComment(Post post, PostMember author, String content) {

        PostComment postComment = post.addComment(author, content);

        eventPublisher.publish(
                new CommentCreatedEvent(
                        CommentCreatedPayload.fromPostComment(postComment)
                )
        );

        return postComment;
    }
}
