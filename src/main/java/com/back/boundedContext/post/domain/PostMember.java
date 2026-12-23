package com.back.boundedContext.post.domain;
import com.back.global.jpa.BaseIdAndTimeManual;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "POST_MEMBER") // Table로 지정 안 해주면 PostMember로 이름이 지정 됨
@NoArgsConstructor
@Getter
public class PostMember extends BaseIdAndTimeManual {
    @Column(unique = true)
    private String username;
    private String password;
    private String nickname;
    private int activityScore;
}