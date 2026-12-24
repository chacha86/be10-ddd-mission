package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.boundedContext.member.service.MemberService;
import com.back.shared.post.dto.PostCommentDto;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberFacade memberFacade;

    //글 작성
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(PostCreatedEvent postCreatedEvent) {
        PostDto postDto = postCreatedEvent.getPostDto();

        memberFacade.findById(postDto.getAuthorId()).ifPresent(member ->
                member.increaseActivityScore(3));
    }

    // 댓글 작성
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(PostCommentCreatedEvent commentCreatedEvent) {
        PostCommentDto postCommentDto = commentCreatedEvent.getPostCommentDto();

        memberFacade.findById(postCommentDto.getAuthorId()).ifPresent(member -> {
            member.increaseActivityScore(1);
        });
    }
}
