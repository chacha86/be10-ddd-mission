package com.back.boundedContext.post.app.useCase;

import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.repository.PostMemberRepository;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSyncMemberUseCase {

    private final PostMemberRepository postMemberRepository;

    public PostMember syncMember(MemberInfo memberInfo) {
        return postMemberRepository.save(
                new PostMember(memberInfo)
        );
    }
}
