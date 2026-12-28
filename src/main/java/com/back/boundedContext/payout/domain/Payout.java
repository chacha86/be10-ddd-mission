package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;
import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.*;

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

    public void addItem(PayoutItem item) {
        this.totalAmount += item.getAmount();
        this.addItem(item);
        item.setPayout(this);
    }
}
