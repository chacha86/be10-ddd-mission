package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseIdAndTimeManual;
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
public class Wallet extends BaseIdAndTimeManual {

    //using many to one although the logic is one member having one wallet bc business logic 1:1 doesn't necessarily mean onetoone mapping
    @ManyToOne(fetch = FetchType.LAZY)
    private CashMember holder;

    public Wallet(CashMember holder) {
        super(holder.getId());
        this.holder = holder;
    }
}
