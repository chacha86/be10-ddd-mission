package com.back.boundedContext.payout.out;

import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PayoutCandidateItemRepository extends JpaRepository<PayoutCandidateItem, Integer> {
    /**
     * 정산 항목이 연결되지 않았고 기준 시각 전에 결제된 후보를 수령인과 후보 ID 순으로 조회한다.
     *
     * @param paymentDate 이 시각과 같거나 이후에 결제된 후보는 제외한다.
     * @param pageable 조회할 페이지와 최대 후보 수
     */
    List<PayoutCandidateItem> findByPayoutItemIsNullAndPaymentDateBeforeOrderByPayeeAscIdAsc(
            LocalDateTime paymentDate, Pageable pageable
    );
}
