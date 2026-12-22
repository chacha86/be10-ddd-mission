package com.back.boundedContext.member.eventListener;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.member.service.MemberService;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberService memberService;

    /**
     * 게시글 생성 이벤트 리스너로, 게시글 생성 후 일어날 동작들을 정의한다.
     * @param event 게시글 생성 이벤트
     */
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void handle(PostCreatedEvent event) {
        Member member = memberService.findById(event.getPost().getAuthorId()).get();

        // 회원 점수 증가
        member.increaseActivityScore(3);
        System.out.println("::: 게시글 생성 :::\n생성자Id > "+event.getPost().getAuthorId());
    }

    /**
     * 게시글 댓글 생성 이벤트 리스너로, 댓글 생성 후 일어날 동작들을 정의한다.
     * @param event 게시글 댓글 생성 이벤트
     */
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void handle(PostCommentCreatedEvent event) {
        Member member = memberService.findById(event.getPostComment().getAuthorId()).get();

        // 회원 점수 증가
        member.increaseActivityScore(1);
        System.out.println("::: 댓글 생성 :::\n생성자Id > "+event.getPostComment().getAuthorId());
    }
}