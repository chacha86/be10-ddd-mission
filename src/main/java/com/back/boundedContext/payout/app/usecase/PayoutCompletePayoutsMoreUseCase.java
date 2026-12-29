package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.out.repository.PayoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutCompletePayoutsMoreUseCase {

    private final PayoutRepository payoutRepository;

    public Integer completePayoutsMore(int limit) {
        List<Payout> activePayouts = findActivePayouts(limit);

        if (activePayouts.isEmpty())
            return 0;

        activePayouts.forEach(Payout::completePayout);

        return activePayouts.size();
    }

    private List<Payout> findActivePayouts(int limit) {
        return payoutRepository.findByPayoutDateIsNullAndTotalAmountGreaterThanOrderById(0, Limit.of(limit));
    }
}
