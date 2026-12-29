package com.back.boundedContext.payout.app;

import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.entity.PayoutMember;
import com.back.boundedContext.payout.out.PayoutCandidateItemRepository;
import com.back.boundedContext.payout.out.PayoutMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutQueryService {

    private final PayoutMemberRepository payoutMemberRepository;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    public List<PayoutCandidateItem> findPayoutCandidateItems() {
        return payoutCandidateItemRepository.findAll();
    }

    public PayoutMember getSystemMember() {
        return payoutMemberRepository.findByUsername("system")
                .orElseThrow(() -> new IllegalStateException(
                        "시스템 회원이 존재하지 않습니다."
                ));
    }

    public PayoutMember getMemberById(int id) {
        return payoutMemberRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        "정산 회원이 존재하지 않습니다. id: " + id
                ));
    }
}
