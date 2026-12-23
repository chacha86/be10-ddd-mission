package com.back.boundedContext.post.app;

import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.repository.PostMemberRepository;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostMemberFacade {

    private final PostMemberRepository postMemberRepository;

    @Transactional
    public void syncMember(MemberDto memberDto) {
        postMemberRepository.save(memberDto.toPostMember());
    }

    @Transactional(readOnly = true)
    public Optional<PostMember> findByUsername(String username) {
        return postMemberRepository.findByUsername(username);
    }

}
