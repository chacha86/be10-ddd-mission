package com.back.boundedContext.member.app.facade;

import com.back.boundedContext.member.app.useCase.MemberGetRandomSecureTipUseCase;
import com.back.boundedContext.member.app.useCase.MemberJoinUseCase;
import com.back.boundedContext.member.domain.Member;
import com.back.global.dto.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberFacade {
	private final MemberSupport memberSupport;
	private final MemberJoinUseCase memberJoinUseCase;
	private final MemberGetRandomSecureTipUseCase memberGetRandomSecureTipUseCase;


	@Transactional
	public RsData<Member> join(String username, String password, String nickname) {
		return memberJoinUseCase.join(username, password, nickname);
	}

	public long count() {
		return memberSupport.count();
	}

	public Optional<Member> findByUsername(String username) {
		return memberSupport.findByUsername(username);
	}

	public Optional<Member> findById(int id) {
		return memberSupport.findById(id);
	}

	public String getRandomSecureTip() {
		return memberGetRandomSecureTipUseCase.getRandomSecureTip();
	}
}