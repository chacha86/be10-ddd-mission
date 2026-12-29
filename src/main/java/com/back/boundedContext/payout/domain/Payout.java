package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.ModelTypeCodes;
import com.back.shared.payout.event.PayoutCompletedEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;
import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@Table(name = "PAYOUT_PAYOUT")
@NoArgsConstructor(access = PROTECTED)
public class Payout extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private PayoutMember payee;

    @OneToMany(mappedBy = "payout", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
    private List<PayoutItem> items = new ArrayList<>();

    private Long totalAmount;

    private LocalDateTime payoutDate;

    public Payout(PayoutMember payee) {
        this.totalAmount = 0L;
        this.payee = payee;
    }

    public void addItem(PayoutCandidateItem candidate) {
        PayoutItem item = toPayoutItem(candidate);
        this.totalAmount += item.getAmount();
        this.items.add(item);
        item.setPayout(this);
        candidate.setPayoutItem(item);
    }

    private PayoutItem toPayoutItem(PayoutCandidateItem candidate) {
        return PayoutItem.builder()
                .eventType(candidate.getEventType())
                .payer(candidate.getPayer())
                .amount(candidate.getAmount())
                .relTypeCode(ModelTypeCodes.PAYOUT_CANDIDATE_ITEM)
                .relId(candidate.getId())
                .build();
    }

    public void completePayout() {
        payoutDate = LocalDateTime.now();
        publishEvent(new PayoutCompletedEvent(payee.getId(), totalAmount));
    }
}
