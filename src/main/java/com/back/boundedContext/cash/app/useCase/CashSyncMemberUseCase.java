package com.back.boundedContext.cash.app.useCase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.dto.CashMemberInfo;
import com.back.shared.cash.event.CashMemberCreatedEvent;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashSyncMemberUseCase {

    private final CashMemberRepository cashMemberRepository;
    private final EventPublisher eventPublisher;

    public CashMember syncMember(MemberInfo memberInfo) {

        boolean isNew = !cashMemberRepository.existsById(memberInfo.id());

        CashMember cashMember = cashMemberRepository.save(
                new CashMember(memberInfo)
        );

        if (isNew) {
            eventPublisher.publish(
                    new CashMemberCreatedEvent(
                            new CashMemberInfo(cashMember)
                    )
            );

        }

        return cashMember;
    }
}
