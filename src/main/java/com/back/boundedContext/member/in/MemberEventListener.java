package com.back.boundedContext.member.in;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.MemberFacade;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

/**
 * 다른 도메인에서 전달받은 이벤트를 처리합니다.
 */
@Component
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberFacade memberFacade;

    /**
     * 게시글 등록이 완료된 후(AFTER_COMMIT) 작성자에게 활동 점수를 지급합니다.
     * 게시글 등록과 별도의 트랜잭션(REQUIRES_NEW)으로 동작하여 게시글 등록에 영향을 주지 않습니다.
     *
     * @param event 게시글 생성 이벤트
     */
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void handle(PostCreatedEvent event) {
        Member member = memberFacade.findById(event.getPost().getAuthorId()).get();

        member.increaseActivityScore(3);
        System.out.println("::: 게시글 생성 :::\n생성자Id > "+event.getPost().getAuthorId());
    }

    /**
     * 댓글 등록이 완료된 후(AFTER_COMMIT) 작성자에게 활동 점수를 지급합니다.
     * 댓글 등록과 별도의 트랜잭션(REQUIRES_NEW)으로 동작하여 댓글 등록에 영향을 주지 않습니다.
     *
     * @param event 댓글 생성 이벤트
     */
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void handle(PostCommentCreatedEvent event) {
        Member member = memberFacade.findById(event.getPostComment().getAuthorId()).get();

        member.increaseActivityScore(1);
        System.out.println("::: 댓글 생성 :::\n생성자Id > "+event.getPostComment().getAuthorId());
    }
}