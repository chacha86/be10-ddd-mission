package com.back.boundedContext.cash.domain;


import com.back.global.jpa.entity.BaseManualIdAndTime;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Table(name = "CASH_WALLET")
@Getter
public class CashWallet extends BaseManualIdAndTime {
    @OneToOne
    private CashMember holder;

    public CashWallet(CashMember cashMember) {
        this.holder = cashMember;
        setId(cashMember.getId());
    }
}
