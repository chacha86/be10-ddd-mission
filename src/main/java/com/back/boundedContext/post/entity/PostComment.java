package com.back.boundedContext.post.entity;

import com.back.boundedContext.member.entity.Member;
import com.back.global.jpa.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class PostComment extends BaseIdAndTime {

  @ManyToOne(fetch = FetchType.LAZY)
  private Post post;

  @ManyToOne(fetch = FetchType.LAZY)
  private Member author;

  @Column(columnDefinition = "TEXT")
  private String content;

  public PostComment(Post post, Member author, String content) {
    this.post = post;
    this.author = author;
    this.content = content;
  }
}
