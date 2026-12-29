package com.back.boundedContext.payout.app.support;

import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.repository.PayoutCandidateItemRepository;
import com.back.boundedContext.payout.out.repository.PayoutMemberRepository;
import com.back.boundedContext.payout.out.repository.PayoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PayoutSupport {

    private final PayoutRepository payoutRepository;
    private final PayoutMemberRepository payoutMemberRepository;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    public PayoutMember findSystemMember() {
        return payoutMemberRepository.findByUsername("system").get();
    }

    public Optional<PayoutMember> findPayoutMemberRef(int memberId) {
        return payoutMemberRepository.findById(memberId);
    }

    public List<PayoutCandidateItem> findPayoutCandidateItems() {
        return payoutCandidateItemRepository.findAll();
    }
}
