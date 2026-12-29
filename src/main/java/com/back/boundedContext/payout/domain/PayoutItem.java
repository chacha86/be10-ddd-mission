package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PAYOUT_ITEM")
@NoArgsConstructor
@Getter
public class PayoutItem extends BaseIdAndTime {
    @ManyToOne(fetch = FetchType.LAZY)
    private Payout payout;

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember sender;

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember receiver;

    private int orderId;
    private String orderItemName;

    @Enumerated(EnumType.STRING)
    private EventType eventType;
    private long price;

    public PayoutItem(Payout payout, PayoutMember sender, PayoutMember receiver, int orderId, String orderItemName, EventType eventType, long price) {
        this.payout = payout;
        this.sender = sender;
        this.receiver = receiver;
        this.orderId = orderId;
        this.orderItemName = orderItemName;
        this.eventType = eventType;
        this.price = price;
    }
}
