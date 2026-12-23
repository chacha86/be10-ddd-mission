package com.back.shared.member.domain;

import com.back.shared.member.dto.MemberInfo;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@NoArgsConstructor
public abstract class ReplicaMember extends BaseMember {

    @Id
    private int id;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;

    public ReplicaMember(MemberInfo memberInfo) {
        super(memberInfo.username(), "", memberInfo.nickname(), memberInfo.activityScore());

        this.id = memberInfo.id();
        this.createDate = memberInfo.createDate();
        this.modifyDate = memberInfo.modifyDate();
    }
}