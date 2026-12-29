package com.back.boundedContext.payout.out.repository;

import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;
import java.time.LocalDateTime;
import java.util.List;

public interface PayoutCandidateItemRepository extends JpaRepository<PayoutCandidateItem, Integer> {
    List<PayoutCandidateItem> findByPayoutItemIsNullAndPaymentDateBeforeOrderById(LocalDateTime paymentDate, Limit limit);
}
