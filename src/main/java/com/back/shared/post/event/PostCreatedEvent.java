package com.back.shared.post.event;

import lombok.Getter;

public class PostCreatedEvent {
    @Getter
    private final int creatorId;

    public PostCreatedEvent(int creatorId) {
        this.creatorId = creatorId;
    }
}
