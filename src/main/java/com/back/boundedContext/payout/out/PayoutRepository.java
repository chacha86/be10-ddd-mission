package com.back.boundedContext.payout.out;

import com.back.boundedContext.payout.domain.entity.Payout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayoutRepository
        extends JpaRepository<Payout, Integer> {
}