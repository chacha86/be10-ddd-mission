package com.back.shared.post.event;

import com.back.shared.post.dto.post.CommentCreatedPayload;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CommentCreatedEvent {

    private final CommentCreatedPayload commentCreatedPayload;
}
