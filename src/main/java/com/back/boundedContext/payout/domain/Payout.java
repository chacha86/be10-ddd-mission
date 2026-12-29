package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.ModelTypeCodes;
import com.back.shared.payout.event.settlement.PayoutCompletedEvent;
import com.back.shared.payout.event.settlement.PayoutSettlementAmount;
import com.back.shared.payout.event.settlement.PayoutSettlementCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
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

        List<PayoutSettlementAmount> amounts = Arrays.stream(PayoutEventType.values())
                .map(this::toSettlementAmount)
                .filter(settlement -> settlement.amount() > 0)
                .toList();

        publishEvent(new PayoutCompletedEvent(this.getId(), payee.getId(), amounts));
    }

    private PayoutSettlementAmount toSettlementAmount(PayoutEventType eventType) {
        long sum = items.stream()
                .filter(payoutItem -> payoutItem.getEventType().equals(eventType))
                .mapToLong(PayoutItem::getAmount)
                .sum();

        return new PayoutSettlementAmount(toCategory(eventType), sum);
    }

    private PayoutSettlementCategory toCategory(PayoutEventType eventType) {
        return switch (eventType) {
            case PAYOUT_PRODUCT_SALES_FEE -> PayoutSettlementCategory.SALES_FEE;
            case PAYOUT_PRODUCT_SALES_AMOUNTS -> PayoutSettlementCategory.SALES_AMOUNT;
        };
    }
}
