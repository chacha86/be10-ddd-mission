package com.back.boundedContext.post.entity;

import com.back.boundedContext.member.entity.Member;
import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor
public class Post extends BaseIdAndTime {

    @ManyToOne(fetch = FetchType.LAZY)
    private Member author;

    private String title;
    private String content;

    @OneToMany(mappedBy = "post", cascade = CascadeType.PERSIST)
    private List<PostComment> commentList = new ArrayList<>();

    public Post(Member author, String title, String content) {
        this.author = author;
        this.title = title;
        this.content = content;
    }

    public PostComment addComment(Member author, String content) {

        PostComment comment = new PostComment(this, author, content);
        commentList.add(comment);
        author.increaseActivityScore(1);

        return comment;
    }
}
