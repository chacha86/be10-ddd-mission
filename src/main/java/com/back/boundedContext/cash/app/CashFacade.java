package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CashFacade {

    private final CashMemberRepository cashMemberRepository;

    @Transactional
    public CashMember syncMember(MemberInfo memberInfo) {
        CashMember cashMember = new CashMember(memberInfo);

        return cashMemberRepository.save(cashMember);
    }

}
