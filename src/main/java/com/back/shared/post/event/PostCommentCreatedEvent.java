package com.back.shared.post.event;

import lombok.Getter;

public class PostCommentCreatedEvent {
    @Getter
    private final int creatorId;

    public PostCommentCreatedEvent(int creatorId) {
        this.creatorId = creatorId;
    }
}
