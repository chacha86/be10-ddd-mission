package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.out.PayoutRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.payout.event.PayoutPaymentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutExecutionUseCase {
    private final PayoutRepository payoutRepository;
    private final EventPublisher eventPublisher;

    public int execution(int limit){
        List<Payout> list = payoutRepository.findByIsExecuteFalseAndExecutionTimeLessThanEqualAndTotalPriceGreaterThanOrderByCreateDateAsc(LocalDateTime.now(),0, Limit.of(limit));

        for(Payout payout : list){

            eventPublisher.publish(new PayoutPaymentEvent(payout.toDto()));
            payout.execute();
            Payout newPayout = new Payout(payout.getReceiver());
            payoutRepository.save(newPayout);

        }

        return list.size();
    }
}
