package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.PayoutMemberRepository;
import com.back.boundedContext.payout.out.PayoutRepository;
import com.back.global.exception.DomainException;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayoutCreateUseCase {

    private final PayoutMemberRepository payoutMemberRepository;
    private final PayoutRepository payoutRepository;

    public void create(PayoutMemberDto dto){
        PayoutMember member = payoutMemberRepository.findById(dto.getId()).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));

        payoutRepository.save(new Payout(member, 0));
    }
}
