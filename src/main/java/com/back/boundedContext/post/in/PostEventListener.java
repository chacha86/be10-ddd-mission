package com.back.boundedContext.post.in;

import com.back.boundedContext.post.app.PostFacade;
import com.back.shared.member.event.MemberJoinedEvent;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.*;
import static org.springframework.transaction.event.TransactionPhase.*;

/**
 * 다른 도메인에서 전달받은 이벤트를 처리합니다.
 */
@Component
@RequiredArgsConstructor
public class PostEventListener {

    private final PostFacade postFacade;

    /**
     * 신규 사용자가 가입한 경우 POST_MEMBER 테이블에 동일한 정보를 추가하여 동기화합니다.
     *
     * @param event 신규 사용자 가입 이벤트
     */
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void handle(MemberJoinedEvent event) {
        postFacade.syncMember(event.getMemberDto());
    }

    /**
     * 사용자의 정보가 수정된 경우 POST_MEMBER 데이터를 수정하여 동기화합니다.
     * @param event
     */
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void handle(MemberModifiedEvent event) {
        postFacade.syncMember(event.getMemberDto());
    }

}
