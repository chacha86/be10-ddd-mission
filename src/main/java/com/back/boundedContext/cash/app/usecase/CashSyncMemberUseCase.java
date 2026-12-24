package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.dto.CashMemberDto;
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
    public CashMember syncMember(MemberDto member) {
        CashMember cashMember = new CashMember(
                member.getId(),
                member.getUsername(),
                "",
                member.getNickname(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getActivityScore()
        );

        boolean isNew = !cashMemberRepository.existsById(member.getId());
        CashMember savedMember = cashMemberRepository.save(cashMember);

        if(isNew) {
            eventPublisher.publish(new CashMemberCreatedEvent(new CashMemberDto(savedMember)));
        }

        return savedMember;
    }
}
