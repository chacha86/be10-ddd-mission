package com.back.shared.post.dto;

import com.back.boundedContext.post.entity.Post;
import lombok.Getter;

@Getter
public class PostDto {
    private int authorId;

    public PostDto(Post post) {
        this.authorId = post.getAuthor().getId();
    }
}
