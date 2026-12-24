package com.back.boundedContext.cash.app.useCase;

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
public class CashSynncUseCase {

    private final CashMemberRepository cashMemberRepository;
    private final EventPublisher eventPublisher;


    @Transactional
    public CashMember syncMember(MemberDto member) {

        boolean isNew = !cashMemberRepository.existsById(member.getId());
        //생성 말고 수정되어도 syncMembers() 동작
        CashMember _member = cashMemberRepository.save(
                new CashMember(
                        member.getId(),
                        member.getCreateDate(),
                        member.getModifyDate(),
                        member.getUsername(),
                        "",
                        member.getNickname(),
                        member.getActivityScore()
                )
        );

        if (isNew) {
            eventPublisher.publish(
                    new CashMemberCreatedEvent(
                            new CashMemberDto(_member)
                    )
            );
        }

        return _member;
    }
}
