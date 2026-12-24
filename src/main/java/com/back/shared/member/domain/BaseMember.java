package com.back.shared.member.domain;


import com.back.global.jpa.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static lombok.AccessLevel.PROTECTED;

@MappedSuperclass
@Getter
@Setter(value = PROTECTED)
@NoArgsConstructor
/**
 * Member와 PostMember가 공유하는 회원 공통 필드와 생성자 정의하는 추상 클래스
 * 바깥에서 회원 필드를 변경하지 못하도록 setter는 protected로 제한
 */
public abstract class BaseMember extends BaseEntity {
  @Column(unique = true)
  private String username;
  private String password;
  private String nickname;
  private int activityScore;

  public BaseMember(String username, String password, String nickname, int activityScore) {
    this.username = username;
    this.password = password;
    this.nickname = nickname;
    this.activityScore = activityScore;
  }
}
