package com.back.shared.post.event;

import com.back.shared.post.dto.PostCommentDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 게시글에 댓글이 생성되었음을 알리는 이벤트입니다.
 * 도메인 간 결합도를 낮추기 위해 {@code PostComment} 엔티티의 정보를 DTO에 담아 전달합니다.
 */
@AllArgsConstructor
@Getter
public class PostCommentCreatedEvent {
    private final PostCommentDto postComment;
}