package com.back.boundedContext.payout.app.useCase;

import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.boundedContext.payout.domain.entity.Payout;
import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.entity.PayoutItem;
import com.back.boundedContext.payout.domain.entity.PayoutMember;
import com.back.boundedContext.payout.out.PayoutCandidateItemRepository;
import com.back.boundedContext.payout.out.PayoutRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PayoutCollectPayoutItemsMoreUseCase {

    private final PayoutRepository payoutRepository;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;
    private final PayoutPolicy payoutPolicy;

    public RsData<Integer> collectPayoutItemsMore(int limit) {

        List<PayoutCandidateItem> candidates = findReadyCandidates(limit);

        if (candidates.isEmpty()) {
            return new RsData<>("200-1", "더 이상 정산할 항목이 없습니다.", 0);
        }

        collectCandidates(candidates);

        return new RsData<>(
                "201-1",
                "%d건의 정산 항목이 생성되었습니다."
                        .formatted(candidates.size()),
                candidates.size()
        );
    }

    private void collectCandidates(List<PayoutCandidateItem> candidates) {
        candidates.stream()
                .collect(Collectors.groupingBy(
                        PayoutCandidateItem::getPayee
                ))
                .forEach(this::collectByPayee);
    }

    private List<PayoutCandidateItem> findReadyCandidates(int limit) {

        return payoutCandidateItemRepository.findReadyCandidates(
                payoutPolicy.getPayoutReadyBefore(),
                PageRequest.of(0, limit)
        );

    }

    private void collectByPayee(
            PayoutMember payee,
            List<PayoutCandidateItem> candidates
    ) {
        Payout payout = payoutRepository
                .findByPayeeAndPayoutDateIsNull(payee)
                .orElseThrow(() -> new IllegalStateException(
                        "활성 정산서가 존재하지 않습니다."
                ));

        candidates.forEach(candidate -> addItem(payout, candidate));
    }

    private void addItem(
            Payout payout,
            PayoutCandidateItem candidate
    ) {
        PayoutItem payoutItem = payout.addItem(
                candidate.getEventType(),
                candidate.getRelTypeCode(),
                candidate.getRelId(),
                candidate.getPaymentDate(),
                candidate.getPayer(),
                candidate.getPayee(),
                candidate.getAmount()
        );

        candidate.assignPayoutItem(payoutItem);
    }
}