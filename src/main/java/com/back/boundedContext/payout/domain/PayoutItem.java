package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "PAYOUT_PAYOUT_ITEM")
public class PayoutItem extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private Payout payout;

    @ManyToOne(fetch = LAZY)
    private PayoutMember payer;

    @Enumerated(value = EnumType.STRING)
    private PayoutEventType eventType;

    @Getter
    private Long amount;

    String relTypeCode;

    private int relId;

    protected void setPayout(Payout payout) {
        this.payout = payout;
    }
}
