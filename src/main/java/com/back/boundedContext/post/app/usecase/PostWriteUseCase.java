package com.back.boundedContext.post.app.usecase;

//20강! member를 참조하지 않게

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

@Service
@RequiredArgsConstructor
public class PostWriteUseCase {

    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;
    private final MemberApiClient memberApiClient;
    //위 직접 호출을 HTTP API 호출로 바꾼다
    //randomSecureTip 으로 호출

    public RsData<Post> write(PostMember author, String title, String content) {
        //글 작성
        Post post = postRepository.save(new Post(author, title, content));

        //author.increaseActivityScore(3);
        // 이벤트 발행 (퍼블리셔에게 알림)
        // 리스너가 있어야 하는데 어디에 위치? 그러나 member나 post랑 닿아있으면 x

        eventPublisher.publish(
                new PostCreatedEvent(
                        new PostDto(post)
                )
        );

        String randomSecureTip = memberApiClient.getRandomSecureTip();

        return new RsData<>(
                "200-1",//상태코드는 알아서 생성
                "%d번 글이 생성되었습니다. 보안 팁: %s"
                        .formatted(post.getId(),randomSecureTip),
                post
        );
    }
}
