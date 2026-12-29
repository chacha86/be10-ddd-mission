package com.back.boundedContext.payout.out;

import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface PayoutCandidateItemRepository
        extends JpaRepository<PayoutCandidateItem, Integer> {

    @Query("""
    SELECT c
    FROM PayoutCandidateItem c
    WHERE c.payoutItem IS NULL
      AND c.paymentDate < :paymentDate
    ORDER BY c.payee.id ASC, c.id ASC
    """)
    List<PayoutCandidateItem> findReadyCandidates(
            @Param("paymentDate") LocalDateTime paymentDate,
            Pageable pageable
    );
}