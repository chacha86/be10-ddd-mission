package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "PAYOUT_PAYOUT_CANDIDATE_ITEM")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PayoutCandidateItem extends BaseIdAndTime {

    @Getter
    @Enumerated(EnumType.STRING)
    private PayoutEventType eventType;

    private LocalDateTime paymentDate;

    @Getter
    @ManyToOne(fetch = LAZY)
    private PayoutMember payer;

    @Getter
    @ManyToOne(fetch = LAZY)
    private PayoutMember payee;

    @Setter
    @OneToOne(fetch = LAZY)
    private PayoutItem payoutItem;

    @Getter
    private long amount;

    String relTypeCode;

    private int relId;

    @Builder
    public PayoutCandidateItem(PayoutEventType eventType, String relTypeCode, int relId, LocalDateTime paymentDate, PayoutMember payer, PayoutMember payee, long amount) {
        this.eventType = eventType;
        this.relTypeCode = relTypeCode;
        this.relId = relId;
        this.paymentDate = paymentDate;
        this.payer = payer;
        this.payee = payee;
        this.amount = amount;
    }

}
