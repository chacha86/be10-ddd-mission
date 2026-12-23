package com.back.boundedContext.post.in;

import com.back.shared.post.dto.post.PostDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostCreatedEvent {
    private PostDto postDto;
}
