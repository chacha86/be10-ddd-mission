package com.back.boundedContext.post.app;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.post.event.PostCreatedEvent;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;

    public long count() {
        return postRepository.count();


    }

    public Post write(Member author, String title, String content) {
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

        return post;
    }

    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
    }

}
