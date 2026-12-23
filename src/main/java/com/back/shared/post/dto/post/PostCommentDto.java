package com.back.shared.post.dto.post;

import com.back.boundedContext.post.domain.PostComment;
import lombok.Getter;

@Getter
public class PostCommentDto {
    private int authorId;

    public PostCommentDto(PostComment postComment){
        this.authorId = postComment.getAuthor().getId();
    }

}
