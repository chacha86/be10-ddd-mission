package com.back.shared.post.dto.post;

import com.back.boundedContext.post.domain.Post;
import com.back.standard.modelType.HasModelTypeCode;

import java.time.LocalDateTime;

public record PostInfo(
        int id,
        LocalDateTime createDate,
        LocalDateTime modifyDate,
        int authorId,
        String title,
        String content
) implements HasModelTypeCode {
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

    @Override
    public String getModelTypeCode() {
        return "Post";
    }
}