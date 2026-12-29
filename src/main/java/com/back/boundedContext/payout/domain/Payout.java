package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 회원별 정산서
 */
@Entity
@Table(name = "PAYOUT_PAYOUT")
@Getter
@NoArgsConstructor
public class Payout extends BaseIdAndTime {

    // 정산금을 지급받을 회원
    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember payee;

    @Setter
    private LocalDateTime payoutDate;

    private long amount;

    @OneToMany(mappedBy = "payout", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    private List<PayoutItem> items = new ArrayList<>();

    public Payout(PayoutMember payee) {
        this.payee = payee;
    }

    /**
     * 정산에 포함될 Item을 추가
     *
     * @param eventType 정산 유형
     * @param relTypeCode 관련 모델 종류 (Ex.{@link com.back.boundedContext.market.domain.OrderItem})
     * @param relId 관련 모델 ID (relTypeCode 객체의 ID)
     * @param payDate 결제일시 (구매자가 결제한 일시)
     * @param payer 지급하는 회원 (구매자 ID)
     * @param payee 지급받는 회원 (판매자 ID)
     * @param amount 정산 금액
     * @return
     */
    public PayoutItem addItem(
            PayoutEventType eventType,
            String relTypeCode,
            int relId,
            LocalDateTime payDate,
            PayoutMember payer,
            PayoutMember payee,
            long amount
    ) {
        PayoutItem payoutItem = new PayoutItem(
                this, eventType, relTypeCode, relId, payDate, payer, payee, amount
        );
        items.add(payoutItem);
        this.amount += amount;

        return payoutItem;
    }
}
