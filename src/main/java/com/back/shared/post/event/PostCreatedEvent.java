package com.back.shared.post.event;

import com.back.shared.post.dto.post.PostCreatedPayload;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PostCreatedEvent {

    private final PostCreatedPayload postCreatedPayload;
}
