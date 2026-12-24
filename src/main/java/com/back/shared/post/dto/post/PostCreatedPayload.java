package com.back.shared.post.dto.post;


import com.back.boundedContext.post.domain.Post;

import java.time.LocalDateTime;

public record PostCreatedPayload(
        int id,
        LocalDateTime createDate,
        LocalDateTime modifyDate,
        int authorId,
        String authorName,
        String title,
        String content
) {
    public static PostCreatedPayload fromPost(Post post) {

        return new PostCreatedPayload(
                post.getId(),
                post.getCreateDate(),
                post.getModifyDate(),
                post.getAuthor().getId(),
                post.getAuthor().getNickname(),
                post.getTitle(),
                post.getContent()
        );
    }
}
