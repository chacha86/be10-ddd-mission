package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PAYOUT")
@NoArgsConstructor
@Getter
public class Payout extends BaseIdAndTime {
    @OneToMany(mappedBy = "payout", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    private List<PayoutItem> items;

    @ManyToOne
    private PayoutMember receiver;

    private LocalDateTime executionTime;
    private long totalPrice;

    public Payout(PayoutMember receiver){
        this.receiver = receiver;
        this.totalPrice = totalPrice;
        this.items = new ArrayList<>();
        this.totalPrice = 0L;
    }

    public void addItem(PayoutItem item){

        items.add(item);
        totalPrice += item.getPrice();
    }
}
