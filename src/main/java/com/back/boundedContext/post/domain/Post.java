package com.back.boundedContext.post.domain;

import com.back.boundedContext.member.domain.Member;
import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.*;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "POST_POST")
public class Post extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private PostMember author;

    private String title;
    private String content;

    @OneToMany(mappedBy = "post", cascade = CascadeType.PERSIST)
    private List<PostComment> commentList = new ArrayList<>();

    public Post(PostMember author, String title, String content) {
        this.author = author;
        this.title = title;
        this.content = content;
    }

    public PostComment addComment(PostMember author, String content) {

        PostComment comment = new PostComment(this, author, content);
        commentList.add(comment);

        return comment;
    }
}
