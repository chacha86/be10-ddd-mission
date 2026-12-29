package com.back.boundedContext.payout.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.dto.OrderItemDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "PAYOUT_CANDIDATE_ITEM")
@NoArgsConstructor
@Getter
public class PayoutCandidateItem extends BaseIdAndTime {
    public PayoutCandidateItem(PayoutMember sender, PayoutMember receiver, int orderId, String orderItemName, EventType eventType, long price) {
        this.sender = sender;
        this.receiver = receiver;
        this.orderId = orderId;
        this.orderItemName = orderItemName;
        this.eventType = eventType;
        this.price = price;
        this.payoutAvailableDate = LocalDateTime.now().plusDays(PayoutPolicy.PAYOUT_READY_WAITING_DAYS);
    }

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember sender;

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember receiver;

    private int orderId;
    private String orderItemName;

    @Enumerated(EnumType.STRING)
    private EventType eventType;
    private long price;

    private LocalDateTime payoutAvailableDate;
    private boolean isMoved = false;

    public void moved(){
        isMoved = true;
    }
}
