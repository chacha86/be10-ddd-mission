package com.back.boundedContext.cash.domain;


import com.back.global.exception.DomainException;
import com.back.global.jpa.entity.BaseEntity;
import com.back.global.jpa.entity.BaseManualIdAndTime;
import com.back.shared.cash.dto.WalletDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Table(name = "CASH_WALLET")
public class CashWallet extends BaseManualIdAndTime {
    @OneToOne
    private CashMember holder;

    @Getter
    private long balance;

    @OneToMany(mappedBy = "wallet", cascade = (CascadeType.PERSIST), orphanRemoval = true)
    private List<CashLog> cashLogs = new ArrayList<>();

    public CashWallet(CashMember cashMember) {
        this.holder = cashMember;
        setId(cashMember.getId());
    }

    public boolean hasBalance() {
        return balance > 0;
    }

    public void credit(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        if(amount < 0) throw new DomainException("404-1", "잘못된 금액");
        balance += amount;

        addCashLog(amount, eventType, relTypeCode, relId);
    }

    public void credit(long amount, CashLog.EventType eventType, BaseEntity rel) {
        credit(amount, eventType, rel.getModelTypeCode(), rel.getId());
    }

    public void credit(long amount, CashLog.EventType eventType) {
        credit(amount, eventType, holder);
    }

    public void debit(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        if(amount < 0) throw new DomainException("404-1", "잘못된 금액");
        if(balance < amount) throw new DomainException("404-4", "잔액이 모자랍니다.");
        balance -= amount;

        addCashLog(-amount, eventType, relTypeCode, relId);
    }

    public void debit(long amount, CashLog.EventType eventType, BaseEntity rel) {
        debit(amount, eventType, rel.getModelTypeCode(), rel.getId());
    }

    public void debit(long amount, CashLog.EventType eventType) {
        debit(amount, eventType, holder);
    }

    private CashLog addCashLog(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        CashLog cashLog = new CashLog(
                eventType,
                relTypeCode,
                relId,
                holder,
                this,
                amount,
                balance
        );

        cashLogs.add(cashLog);

        return cashLog;
    }

    public WalletDto toDto(){
        return new WalletDto(getId(), getCreateDate(), getModifyDate(), getId(), getBalance());
    }
}
