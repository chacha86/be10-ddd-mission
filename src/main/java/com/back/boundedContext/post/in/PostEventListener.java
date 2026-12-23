package com.back.boundedContext.post.in;

import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.boundedContext.post.domain.PostMember;
import com.back.shared.member.event.MemberJoinEvent;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class PostEventListener {
    private final PostFacade postFacade;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(MemberJoinEvent event){

        postFacade.syncMember(event.getMember());

    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(MemberModifiedEvent event){
        System.out.println("=== : " + event.getMember().getActivityScore());
        postFacade.syncMember(event.getMember());
    }
}
