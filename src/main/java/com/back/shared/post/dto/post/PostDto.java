package com.back.shared.post.dto.post;

import com.back.boundedContext.post.domain.Post;
import lombok.Getter;

@Getter
public class PostDto {
    private int authorId;

    public PostDto(Post post) {
        this.authorId = post.getAuthor().getId();
    }
}
