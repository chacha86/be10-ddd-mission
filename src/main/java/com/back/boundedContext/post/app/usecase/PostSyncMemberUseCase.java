package com.back.boundedContext.post.app.usecase;

import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.repository.PostMemberRepository;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostSyncMemberUseCase {

    private final PostMemberRepository postMemberRepository;

    @Transactional
    public void syncMember(MemberDto memberDto) {
        postMemberRepository.save(PostMember.of(memberDto));
    }
}
