package com.back.boundedContext.member.in;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@Service
@RequiredArgsConstructor
public class MemberEventListener {
	private final MemberFacade memberFacade;

	// 발행한 쪽에서 커밋을 한 다음에 트랜잭션을 시작해라
	@TransactionalEventListener(phase = AFTER_COMMIT)
	@Transactional(propagation = REQUIRES_NEW)
	public void handle(PostCreatedEvent event) {
		Member member = memberFacade.findById(event.getPost().getAuthorId()).get();

		member.increaseActivityScore(3);
	}

	@TransactionalEventListener(phase = AFTER_COMMIT)
	@Transactional(propagation = REQUIRES_NEW)
	public void handle(PostCommentCreatedEvent event) {
		Member member = memberFacade.findById(event.getPostComment().getAuthorId()).get();

		member.increaseActivityScore(1);
	}
}