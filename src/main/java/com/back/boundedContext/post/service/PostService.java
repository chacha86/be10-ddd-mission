package com.back.boundedContext.post.service;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.post.entity.PostComment;
import com.back.shared.post.dto.CommentCreatedPayload;
import com.back.shared.post.dto.PostCreatedPayload;
import com.back.boundedContext.post.entity.Post;
import com.back.boundedContext.post.repository.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.post.event.CommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;

    @Transactional
    public Post write(Member author, String title, String content) {

        Post post = new Post(author, title, content);

        eventPublisher.publish(
                new PostCreatedEvent(
                        PostCreatedPayload.fromPost(post)
                )
        );

        return postRepository.save(post);
    }

    @Transactional
    public PostComment writeComment(Post post, Member author, String content) {

        PostComment postComment = post.addComment(author, content);

        eventPublisher.publish(
                new CommentCreatedEvent(
                        CommentCreatedPayload.fromPostComment(postComment)
                )
        );

        return postComment;
    }

    public long count() {

        return postRepository.count();
    }

    public List<Post> findAll() {
        return postRepository.findAll(Sort.by("id"));
    }
}
