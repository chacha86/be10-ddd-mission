package com.back.boundedContext.member.out;

import com.back.boundedContext.member.app.MemberService;
import com.back.boundedContext.member.domain.Member;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Optional;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

public interface MemberRepository extends JpaRepository<Member, Integer> {
    Optional<Member> findByUsername(String username);

    @Component
    @RequiredArgsConstructor
    class MemberEventListener {
        private final MemberService memberService;

        @TransactionalEventListener(phase = AFTER_COMMIT)
        @Transactional(propagation = REQUIRES_NEW)
        public void handle(PostCreatedEvent event) {
            Member member = memberService.findById(event.getPost().getAuthorId()).get();

            member.increaseActivityScore(3);
        }

        @TransactionalEventListener(phase = AFTER_COMMIT)
        @Transactional(propagation = REQUIRES_NEW)
        public void handle(PostCommentCreatedEvent event) {
            Member member = memberService.findById(event.getPostComment().getAuthorId()).get();

            member.increaseActivityScore(1);
        }
    }
}