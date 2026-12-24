package com.back.boundedContext.cash.domain;

import com.back.global.entity.BaseManualIdAndAutoTime;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CASH_WALLET")
@NoArgsConstructor
@Getter
public class Wallet extends BaseManualIdAndAutoTime {
    @ManyToOne(fetch = FetchType.LAZY)
    private CashMember holder;

    public Wallet(CashMember holder) {
        //멤버 등록시
        super(holder.getId());//id 등록해주고, 필드채우기
        this.holder = holder;
    }
}