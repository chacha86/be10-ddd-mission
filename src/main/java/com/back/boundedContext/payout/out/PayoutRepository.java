package com.back.boundedContext.payout.out;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutMember;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PayoutRepository extends JpaRepository<Payout, Integer> {
    Optional<Payout> findTopByReceiverOrderByCreateDateDesc(PayoutMember member);
    List<Payout> findByIsExecuteFalseAndExecutionTimeLessThanEqualAndTotalPriceGreaterThanOrderByCreateDateAsc(LocalDateTime now,int totalPrice, Limit limit);
}
