package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.out.PayoutRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.payout.event.PayoutPaymentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutExecutionUseCase {
    private final PayoutRepository payoutRepository;
    private final EventPublisher eventPublisher;

    public void execution(){
        List<Payout> list = payoutRepository.findByExecutionTimeLessThanEqual(LocalDateTime.now());
        for(Payout payout : list){
            if(payout.getTotalPrice() == 0) continue;
            if(payout.isExecute()) continue;

            eventPublisher.publish(new PayoutPaymentEvent(payout.toDto()));
            payout.execute();
            Payout newPayout = new Payout(payout.getReceiver());
            payoutRepository.save(newPayout);

        }
    }
}
