package com.back.shared.post.dto.post;

import com.back.boundedContext.post.domain.Post;

import java.time.LocalDateTime;

public record PostInfo(
        int id,
        LocalDateTime createDate,
        LocalDateTime modifyDate,
        int authorId,
        String title,
        String content
) {
    public static PostInfo fromPost(Post post) {
        return new PostInfo(
                post.getId(),
                post.getCreateDate(),
                post.getModifyDate(),
                post.getAuthor().getId(),
                post.getTitle(),
                post.getContent()
        );
    }
}