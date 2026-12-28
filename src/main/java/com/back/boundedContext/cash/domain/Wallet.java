package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseManualIdAndTime;
import com.back.shared.cash.dto.WalletDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.LAZY;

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
    @Column(nullable = false, precision = 18)
    private BigDecimal balance;

    public Wallet(
            CashMember holder
    ) {
        super(holder.getId());
        this.holder = holder;
        this.balance = BigDecimal.ZERO;
    }

    public WalletDto toDto() {
        return new WalletDto(getId(), balance);
    }

    public boolean canPay(BigDecimal amount) {
        return balance.subtract(amount).signum() >= 0;
    }

    public void credit(Entry credit) {
        balance = balance.add(credit.amount());
        addCashLogCredit(credit);
    }

    public void debit(Entry debit) {
        balance = balance.subtract(debit.amount());
        addCashLogDebit(debit);
    }

    private void addCashLogCredit(Entry credit) {
        cashLogs.add(CashLog.builder()
                .wallet(this)
                .eventType(credit.eventType())
                .amount(credit.amount())
                .balance(balance)
                .relTypeCode(credit.relTypeCode())
                .relId(credit.relId())
                .build());
    }

    private void addCashLogDebit(Entry debit) {
        cashLogs.add(CashLog.builder()
                .wallet(this)
                .eventType(debit.eventType())
                .amount(debit.amount().negate())
                .balance(balance)
                .relTypeCode(debit.relTypeCode())
                .relId(debit.relId())
                .build());
    }
}
