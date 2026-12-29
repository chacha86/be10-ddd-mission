package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutItem;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.PayoutCandidateItemRepository;
import com.back.boundedContext.payout.out.PayoutItemRepository;
import com.back.boundedContext.payout.out.PayoutRepository;
import com.back.global.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CollectPayoutItemsMoreUseCase {
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;
    private final PayoutRepository payoutRepository;
    private final PayoutItemRepository payoutItemRepository;

    public int collect(int limit){
        List<PayoutCandidateItem> candidates = payoutCandidateItemRepository
                .findByIsMovedFalseAndPayoutAvailableDateLessThanEqualOrderByPayoutAvailableDateAsc(LocalDateTime.now(), Limit.of(limit));

        for(PayoutCandidateItem item : candidates){
            item.moved();
            Payout payout = payoutRepository.findTopByReceiverOrderByCreateDateDesc(item.getReceiver()).orElseThrow(() -> new DomainException("404-4", "회원을 찾을 수 없습니다."));
            PayoutItem payoutItem = new PayoutItem(
                    payout,
                    item.getSender(),
                    item.getReceiver(),
                    item.getOrderId(),
                    item.getOrderItemName(),
                    item.getEventType(),
                    item.getPrice()
            );
            payoutItemRepository.save(payoutItem);
            payout.addItem(payoutItem);

        }
        return (int) candidates.stream().count();
    }
}
