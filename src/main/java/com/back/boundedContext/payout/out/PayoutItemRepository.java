package com.back.boundedContext.payout.out;

import com.back.boundedContext.payout.domain.PayoutItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayoutItemRepository extends JpaRepository<PayoutItem, Integer> {
}
