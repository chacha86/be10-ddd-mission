package com.back.boundedContext.post.domain;

import com.back.shared.member.domain.ReplicaMember;
import com.back.shared.member.dto.MemberInfo;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "POST_MEMBER")
@NoArgsConstructor
@Getter
public class PostMember extends ReplicaMember {

    public PostMember(MemberInfo memberInfo) {
        super(memberInfo);
    }
}
