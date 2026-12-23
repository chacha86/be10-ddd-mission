package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.out.repository.CashMemberRepository;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CashMemberFacade {

    private final CashMemberRepository cashMemberRepository;

    @Transactional
    public void syncMember(MemberDto memberDto) {
        cashMemberRepository.save(memberDto.toCashMember());
    }
}
