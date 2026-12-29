package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.boundedContext.payout.out.repository.PayoutCandidateItemRepository;
import com.back.boundedContext.payout.out.repository.PayoutRepository;
import com.back.global.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static java.util.stream.Collectors.groupingBy;

@Service
@RequiredArgsConstructor
public class PayoutCollectPayoutItemsMoreUseCase {

    private final PayoutRepository payoutRepository;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    public int collectPayoutItemsMore(int limit) {
        List<PayoutCandidateItem> candidates = findReadyCandidates(limit);

        candidates.stream()
                .collect(groupingBy(PayoutCandidateItem::getPayee))
                .forEach(this::addToActivePayout);

        return candidates.size();
    }

    private void addToActivePayout(PayoutMember payee, List<PayoutCandidateItem> candidates) {
        Payout payout = findActivePayout(payee);

        for (PayoutCandidateItem candidate : candidates) {
            payout.addItem(candidate);
        }

        //payout.completePayout();
    }

    private List<PayoutCandidateItem> findReadyCandidates(int limit) {
        LocalDateTime cutoff = LocalDate.now()
                .minusDays(PayoutPolicy.PAYOUT_READY_WAITING_DAYS)
                .atStartOfDay();

        return payoutCandidateItemRepository
                .findByPayoutItemIsNullAndPaymentDateBeforeOrderById(cutoff, Limit.of(limit));
    }

    private Payout findActivePayout(PayoutMember payee) {
        return payoutRepository.findByPayeeAndPayoutDateIsNull(payee)
                .orElseThrow(() -> new DomainException(
                        "404-1", "진행 중인 정산서가 없습니다. payeeId = " + payee.getId()));
    }
}
