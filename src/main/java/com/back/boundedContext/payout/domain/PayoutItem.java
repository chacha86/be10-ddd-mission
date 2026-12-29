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

    public enum EventType{
        수수료,
        판매_대금
    }

    @ManyToOne(fetch = FetchType.LAZY)
    private Payout payout;

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember sender;

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember reciver;

    private int orderId;
    private String orderItemName;

    @Enumerated(EnumType.STRING)
    private EventType eventType;
    private long price;
}
