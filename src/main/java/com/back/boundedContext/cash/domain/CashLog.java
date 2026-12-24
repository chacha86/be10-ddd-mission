package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CASH_LOG")
@NoArgsConstructor
public class CashLog extends BaseIdAndTime {

    @ManyToOne(fetch = FetchType.LAZY)
    private Wallet wallet;

    private long amount;
    private long balance;

    @Enumerated(EnumType.STRING)
    private CashEventType eventType;

    private String relTypeCode;
    private int relId;

    public CashLog(Wallet wallet, long amount, long balance,
                   CashEventType eventType, String relTypeCode, int relId) {
        this.wallet = wallet;
        this.amount = amount;
        this.balance = balance;
        this.eventType = eventType;
        this.relTypeCode = relTypeCode;
        this.relId = relId;
    }
}
