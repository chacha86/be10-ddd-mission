package com.back.boundedContext.post.app;

import com.back.boundedContext.post.out.repository.PostMemberRepository;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostMemberFacade {

    private final PostMemberRepository postMemberRepository;

    public void syncMember(MemberDto memberDto) {
        postMemberRepository.save(memberDto.toPostMember());
    }
}
