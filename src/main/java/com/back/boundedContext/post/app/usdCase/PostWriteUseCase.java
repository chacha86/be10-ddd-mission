package com.back.boundedContext.post.app.usdCase;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.rsData.RsData;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostWriteUseCase {
    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;

    public RsData<Post> write(Member author, String title, String content) {
        // 글 작성
        Post post = postRepository.save(new Post(author, title, content));

        // 이벤트 발행 (퍼블리셔에게 알림)
        eventPublisher.publish(
                new PostCreatedEvent(
                        new PostDto(post)
                )
        );

        return new RsData<>("201-1", "%d번 글이 생성되었습니다.".formatted(post.getId()), post);
    }
}
