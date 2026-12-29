package com.back.shared.post.dto;

import com.back.standard.modelType.HasModelTypeCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

//Jackson is the library that converts between Java objects and JSON.
//For example, Jackson reads "id": 6 from the JSON and passes 6 into the PostDto constructor.
// By the time MarketDataInit calls post.getId(), post is already a Java object. The conversion happens in
// the API client’s .body(...) call.
@AllArgsConstructor
@Getter
public class PostDto implements HasModelTypeCode {
    private int id;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private int authorId;
    private String authorName;
    private String title;
    private String content;

    @Override
    public String getModelTypeCode() {
        return "Post";
    }
}
