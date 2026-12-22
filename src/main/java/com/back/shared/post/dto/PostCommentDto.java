package com.back.shared.post.dto;

import com.back.boundedContext.post.entity.PostComment;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class PostCommentDto {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final int postId;
    private final int authorId;
    private final String content;

    public PostCommentDto(PostComment postComment){
        id = postComment.getId();
        createDate = postComment.getCreateDate();
        modifyDate = postComment.getModifyDate();
        postId = postComment.getPost().getId();
        authorId = postComment.getAuthor().getId();
        content = postComment.getContent();
    }
}
