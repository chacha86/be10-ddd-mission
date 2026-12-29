package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@Table(name = "PAYOUT_PAYOUT_ITEM")
@NoArgsConstructor(access = PROTECTED)
public class PayoutItem extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private Payout payout;

    @ManyToOne(fetch = LAZY)
    private PayoutMember payer;

    @Getter
    @Enumerated(value = EnumType.STRING)
    private PayoutEventType eventType;

    @Getter
    private Long amount;

    String relTypeCode;

    private int relId;

    @Builder
    public PayoutItem(PayoutMember payer, PayoutEventType eventType, Long amount, String relTypeCode, int relId) {
        this.payer = payer;
        this.eventType = eventType;
        this.amount = amount;
        this.relTypeCode = relTypeCode;
        this.relId = relId;
    }

    protected void setPayout(Payout payout) {
        this.payout = payout;
    }
}
