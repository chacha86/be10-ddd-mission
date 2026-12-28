package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@Table(name = "CASH_CASH_LOG")
@NoArgsConstructor(access = PROTECTED)
public class CashLog extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private Wallet wallet;

    @Column(nullable = false, updatable = false, precision = 18)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false, precision = 18)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private EventType eventType;

    @Column(nullable = false, updatable = false)
    private String relTypeCode;

    @Column(nullable = false, updatable = false)
    private int relId;

    @Builder(access = AccessLevel.PACKAGE)
    public CashLog(
            Wallet wallet,
            EventType eventType,
            BigDecimal amount,
            BigDecimal balance,
            int relId,
            String relTypeCode
    ) {
        this.wallet = wallet;
        this.amount = amount;
        this.balance = balance;
        this.eventType = eventType;
        this.relTypeCode = relTypeCode;
        this.relId = relId;
    }
}
