package com.back.boundedContext.post.in;

import com.back.shared.post.PostCommentDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PostCommentCreatedEvent {
    private PostCommentDto postCommentDto;
}
