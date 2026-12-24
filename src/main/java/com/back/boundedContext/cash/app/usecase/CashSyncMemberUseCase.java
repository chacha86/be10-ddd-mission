package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.out.repository.CashMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashMemberCreatedEvent;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CashSyncMemberUseCase {

    private final CashMemberRepository cashMemberRepository;
    private final EventPublisher eventPublisher;

    @Transactional
    public CashMember syncMember(MemberDto memberDto) {
        if (isNewMember(memberDto.getId()))
            publishCashMemberCreatedEvent(memberDto);

        return cashMemberRepository.save(memberDto.toCashMember());
    }

    private void publishCashMemberCreatedEvent(MemberDto memberDto) {
        eventPublisher.publish(new CashMemberCreatedEvent(memberDto));
    }

    private boolean isNewMember(int memberId) {
        return !cashMemberRepository.existsById(memberId);
    }
}
