package com.back.boundedContext.cash.app.useCase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CashSyncMemberUseCase {

    private final CashMemberRepository cashMemberRepository;

    public CashMember syncMember(MemberInfo memberInfo) {
        CashMember cashMember = new CashMember(memberInfo);

        return cashMemberRepository.save(cashMember);
    }
}
