package com.back.boundedContext.payout.domain.entity;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;
import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "PAYOUT_PAYOUT")
@NoArgsConstructor
@Getter
public class Payout extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private PayoutMember payee;

    private LocalDateTime payoutDate;

    private long amount;

    @OneToMany(
            mappedBy = "payout",
            cascade = {PERSIST, REMOVE},
            orphanRemoval = true
    )
    private List<PayoutItem> items = new ArrayList<>();


    public void completePayout() {
        if (payoutDate != null) {
            throw new IllegalStateException("이미 정산되었습니다.");
        }

        this.payoutDate = LocalDateTime.now();
    }

    public Payout(PayoutMember payee) {
        this.payee = payee;
    }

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
                this, eventType, relTypeCode,
                relId, payDate, payer, payee, amount
        );

        items.add(payoutItem);
        this.amount += amount;

        return payoutItem;
    }
}
