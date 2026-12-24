package com.back.boundedContext.post.app;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.rsData.RsData;
import com.back.shared.member.out.MemberApiClient;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 게시글 작성 요청을 처리하는 유스케이스입니다.
 */
@Service
@RequiredArgsConstructor
public class PostWriteUseCase {
    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;
    private final MemberApiClient memberApiClient;

    /**
     * 게시글을 생성하여 저장하고 게시글 생성 이벤트를 발행합니다.
     *
     * @param author 게시글 작성자
     * @param title 게시글 제목
     * @param content 게시글 내용
     * @return 저장된 게시글 엔티티 객체
     */
    public RsData<Post> write(PostMember author, String title, String content) {
        Post post = postRepository.save(new Post(author, title, content));

        eventPublisher.publish(
                new PostCreatedEvent(
                        new PostDto(post)
                )
        );
        String randomSecureTip = memberApiClient.getRandomSecureTip();

        return new RsData<>("201-1", "%d번 글이 생성되었습니다. 보안 팁: %s".formatted(post.getId(), randomSecureTip), post);
    }
}