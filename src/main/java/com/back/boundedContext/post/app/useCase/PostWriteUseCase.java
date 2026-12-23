package com.back.boundedContext.post.app.useCase;

import com.back.boundedContext.member.SecureTipProvider;
import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.rsData.RsData;
import com.back.shared.post.dto.PostCreatedPayload;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostWriteUseCase {

    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;
    private final SecureTipProvider secureTipProvider;

    @Transactional
    public RsData<Post> write(Member author, String title, String content) {

        Post post = new Post(author, title, content);
        postRepository.save(post);

        eventPublisher.publish(
                new PostCreatedEvent(
                        PostCreatedPayload.fromPost(post)
                )
        );

        String randomSecureTip = secureTipProvider.getRandomSecureTip();

        return new RsData<>(
                "201-1",
                "%d번 글이 생성되었습니다. 보안 팁 : %s."
                        .formatted(post.getId(), randomSecureTip),
                post
        );
    }

}
