package com.back.boundedContext.member.in;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.global.exception.DomainException;
import com.back.shared.post.dto.post.CommentCreatedPayload;
import com.back.shared.post.dto.post.PostCreatedPayload;
import com.back.shared.post.event.CommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class MemberEventListener {

    private final MemberFacade memberFacade;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(PostCreatedEvent postCreatedEvent) {

        PostCreatedPayload postCreatedPayload =
                postCreatedEvent.getPostCreatedPayload();

        int authorId = postCreatedPayload.authorId();

        Member member = memberFacade.findById(authorId)
                .orElseThrow(() -> new DomainException("404-1", "회원이 존재하지 않습니다"));

        memberFacade.increaseActivityScore(authorId, 3);
    }

    @EventListener
    public void handle(CommentCreatedEvent commentCreatedEvent) {

        CommentCreatedPayload commentCreatedPayload =
                commentCreatedEvent.getCommentCreatedPayload();


        int authorId = commentCreatedPayload.authorId();

        Member member = memberFacade.findById(authorId)
                .orElseThrow(() -> new DomainException("404-1", "회원이 존재하지 않습니다"));

        memberFacade.increaseActivityScore(authorId, 1);
    }
}