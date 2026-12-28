package com.back.shared.post.dto;

import com.back.standard.HasModelTypeCode;
import com.back.standard.ModelTypeCodes;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class PostDto implements HasModelTypeCode {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final int authorId;
    private final String authorName;
    private final String title;
    private final String content;

    // JSON → 객체 복원용
    @JsonCreator
    public PostDto(
            @JsonProperty("id") int id,
            @JsonProperty("createDate") LocalDateTime createDate,
            @JsonProperty("modifyDate") LocalDateTime modifyDate,
            @JsonProperty("authorId") int authorId,
            @JsonProperty("authorName") String authorName,
            @JsonProperty("title") String title,
            @JsonProperty("content") String content
    ) {
        this.id = id;
        this.createDate = createDate;
        this.modifyDate = modifyDate;
        this.authorId = authorId;
        this.authorName = authorName;
        this.title = title;
        this.content = content;
    }

    @Override
    public String getModelTypeCode() {
        return ModelTypeCodes.POST;
    }
}
