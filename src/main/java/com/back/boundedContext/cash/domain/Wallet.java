package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseManualIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.*;

@Entity
@Table(name = "CASH_WALLET")
@NoArgsConstructor
public class Wallet extends BaseManualIdAndTime {

    @ManyToOne(fetch = LAZY)
    @JoinColumn(nullable = false)
    private CashMember holder;

    @OneToMany(mappedBy = "wallet", cascade = CascadeType.PERSIST)
    private List<CashLog> cashLogs = new ArrayList<>();

    @Getter
    @Column(nullable = false, updatable = false, precision = 18)
    private BigDecimal balance;

    public Wallet(
            CashMember holder
    ) {
        super(holder.getId());
        this.holder = holder;
        this.balance = BigDecimal.ZERO;
    }

    public void credit(BigDecimal amount) {
        balance = balance.add(amount);
        addCashLog(EventType.CREDIT, amount, balance, 0, "relTypeCode");
    }

    public void addCashLog(
            EventType eventType,
            BigDecimal amount,
            BigDecimal balance,
            int relId,
            String relTypeCode
    ) {
        CashLog log = new CashLog(this, eventType, amount, balance, relId, relTypeCode);
        this.cashLogs.add(log);
    }
}
