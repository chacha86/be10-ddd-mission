package com.back.boundedContext.member.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Entity
@Getter
@Table(name = "MEMBER_MEMBER")
public class Member extends BaseIdAndTime {

  private int activityScore = 0;

  @Column(unique = true)
  private String username;
  private String password;
  private String nickname;

  public Member(String username, String password, String nickname) {
    this.username = username;
    this.password = password;
    this.nickname = nickname;
  }

  public void increaseActivityScore(int amount) {
    this.activityScore += amount;
  }
}
