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
     * 정산 후보 한 건을 이 정산서의 항목으로 추가하고 정산 예정 총액을 늘린다.
     * 호출자는 반환된 항목을 원래 후보에 연결해 다음 수집 대상에서 제외한다.
     *
     * @param eventType 플랫폼 수수료 또는 판매 대금
     * @param relTypeCode 정산의 근거가 된 모델 종류(주문 상품은 {@code OrderItem})
     * @param relId 원본 모델의 ID
     * @param payDate 구매자의 결제 완료 시각
     * @param payer 결제한 구매자
     * @param payee 수수료를 받는 system 회원 또는 판매 대금을 받는 판매자
     * @param amount 수령인에게 지급할 금액(원)
     * @return 이 정산서에 새로 추가된 항목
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
