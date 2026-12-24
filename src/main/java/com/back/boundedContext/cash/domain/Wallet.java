package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "wallet")
@NoArgsConstructor
@Getter
public class Wallet extends BaseIdAndTime {
    @ManyToOne(fetch = Lazy)
    private CashMember holder;

    public Wallet(CashMember holder) {
        super(holder.getId())
    }
}
