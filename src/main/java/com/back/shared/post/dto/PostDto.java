package com.back.shared.post.dto;

import com.back.boundedContext.post.domain.Post;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class PostDto {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final int authorId;
    private final String title;
    private final String content;

    public PostDto(Post post){
        id = post.getId();
        createDate = post.getCreateDate();
        modifyDate = post.getModifyDate();
        authorId = post.getAuthor().getId();
        title = post.getTitle();
        content = post.getContent();
    }
}
