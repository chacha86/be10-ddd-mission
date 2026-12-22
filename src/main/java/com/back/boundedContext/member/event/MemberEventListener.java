package com.back.boundedContext.member.event;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.member.service.MemberService;
import com.back.global.exception.DomainException;
import com.back.shared.post.dto.CommentCreatedPayload;
import com.back.shared.post.dto.PostCreatedPayload;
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

    private final MemberService memberService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(PostCreatedEvent postCreatedEvent) {

        PostCreatedPayload postCreatedPayload =
                postCreatedEvent.getPostCreatedPayload();

        int authorId = postCreatedPayload.authorId();

        Member member = memberService.findById(authorId)
                .orElseThrow(() -> new DomainException("404-1", "회원이 존재하지 않습니다"));

        member.increaseActivityScore(3);
    }

    @EventListener
    public void handle(CommentCreatedEvent commentCreatedEvent) {

        CommentCreatedPayload commentCreatedPayload =
                commentCreatedEvent.getCommentCreatedPayload();

        int authorId = commentCreatedPayload.authorId();

        Member member = memberService.findById(authorId)
                .orElseThrow(() -> new DomainException("404-1", "회원이 존재하지 않습니다"));

        member.increaseActivityScore(1);
    }
}