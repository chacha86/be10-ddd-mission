package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.app.support.PayoutSupport;
import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.repository.PayoutRepository;
import com.back.global.exception.DomainException;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PayoutCreatePayoutUseCase {

    private final PayoutSupport payoutSupport;
    private final PayoutRepository payoutRepository;

    @Transactional
    public void createPayout(PayoutMemberDto payee) {
        PayoutMember member = findPayoutMemberRef(payee.getId());
        Payout newPayout = new Payout(member);
        payoutRepository.save(newPayout);
    }

    public PayoutMember findPayoutMemberRef(int id) {
        return payoutSupport
                .findPayoutMemberRef(id)
                .orElseThrow(() -> new DomainException("401-1", "payoutMember 가 없습니다: id = " + id));
    }
}
