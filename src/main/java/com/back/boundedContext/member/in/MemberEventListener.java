package com.back.boundedContext.member.in;

import com.back.boundedContext.member.service.MemberService;
import com.back.shared.post.dto.post.PostCommentDto;
import com.back.shared.post.dto.post.PostDto;
import com.back.boundedContext.post.in.PostCommentCreatedEvent;
import com.back.boundedContext.post.in.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberService memberService;

    //글 작성
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(PostCreatedEvent postCreatedEvent) {
        PostDto postDto = postCreatedEvent.getPostDto();

        memberService.findById(postDto.getAuthorId()).ifPresent(member ->
                member.increaseActivityScore(3));
    }

    // 댓글 작성
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(PostCommentCreatedEvent commentCreatedEvent) {
        PostCommentDto postCommentDto = commentCreatedEvent.getPostCommentDto();

        memberService.findById(postCommentDto.getAuthorId()).ifPresent(member -> {
            member.increaseActivityScore(1);
        });
    }
}
