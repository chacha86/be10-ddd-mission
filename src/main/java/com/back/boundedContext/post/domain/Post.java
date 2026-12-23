package com.back.boundedContext.post.domain;

import com.back.boundedContext.member.domain.Member;
import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.post.dto.PostCommentDto;
import com.back.shared.post.event.PostCommentCreatedEvent;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;

@NoArgsConstructor
@Entity
@Getter
@Table(name = "POST_POST")
public class Post extends BaseIdAndTime {

  @ManyToOne(fetch = FetchType.LAZY)
  private Member author;
  private String title;

  @OneToMany(mappedBy = "post", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
  private List<PostComment> comments = new ArrayList<>();

  @Column(columnDefinition = "LONGTEXT")
  private String content;

  public Post(Member author, String title, String content) {
    this.author = author;
    this.title = title;
    this.content = content;
  }

  public PostComment addComment(Member author, String content) {

    PostComment postComment = new PostComment(this, author, content);
    publishEvent(new PostCommentCreatedEvent(new PostCommentDto(postComment)));

    comments.add(postComment);

    return postComment;
  }

  public boolean hasComments() {
    return !comments.isEmpty();
  }
}
