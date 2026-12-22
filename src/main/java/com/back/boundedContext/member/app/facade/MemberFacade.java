package com.back.boundedContext.member.app.facade;

import com.back.boundedContext.member.app.useCase.MemberJoinUserCase;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberFacade {
	private final MemberRepository memberRepository;
	private final MemberJoinUserCase memberJoinUserCase;


	public Member join(String username, String password, String nickname) {
		return memberJoinUserCase.join(username, password, nickname);
	}

	public long count() {
		return memberRepository.count();
	}

	public Optional<Member> findByUsername(String username) {
		return memberRepository.findByUsername(username);
	}

	public Optional<Member> findById(int id) {
		return memberRepository.findById(id);
	}
}