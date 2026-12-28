package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.PayoutMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import com.back.shared.payout.event.PayoutMemberCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayoutSyncMemberUseCase {

    private final PayoutMemberRepository payoutMemberRepository;
    private final EventPublisher eventPublisher;

    public PayoutMemberDto sync(MemberDto dto){
        boolean isExists = payoutMemberRepository.existsById(dto.getId());

        PayoutMemberDto dto1 = payoutMemberRepository.save(new PayoutMember(
                dto.getId(),
                dto.getCreateDate(),
                dto.getModifyDate(),
                dto.getUsername(),
                dto.getNickname(),
                dto.getActivityScore()
        )).toDto();

        if(!isExists){
            eventPublisher.publish(new PayoutMemberCreatedEvent(dto1));
        }
        return dto1;

    }
}
