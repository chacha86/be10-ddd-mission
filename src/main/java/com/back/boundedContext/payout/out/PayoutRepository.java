package com.back.boundedContext.payout.out;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PayoutRepository extends JpaRepository<Payout, Integer> {
    /**
     * 수령인의 정산서 중 집행 시각({@code payoutDate})이 비어 있는 정산서를 찾는다.
     */
    Optional<Payout> findByPayeeAndPayoutDateIsNull(PayoutMember payee);
}
