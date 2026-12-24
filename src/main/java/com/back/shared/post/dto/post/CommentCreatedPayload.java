package com.back.shared.post.dto.post;

import com.back.boundedContext.post.domain.PostComment;

public record CommentCreatedPayload(
    int commentId,
    int postId,
    int authorId
) {

    public static CommentCreatedPayload fromPostComment(PostComment postComment) {

        return new CommentCreatedPayload(
                postComment.getId(),
                postComment.getPost().getId(),
                postComment.getAuthor().getId()
        );
    }
}
