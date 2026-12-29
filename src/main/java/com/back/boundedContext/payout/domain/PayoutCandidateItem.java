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
    public PayoutCandidateItem(PayoutMember seller, PayoutMember buyer, int orderId, String productName, EventType eventType, long salePrice) {
        this.sender = buyer;
        this.reciver = seller;
        this.orderId = orderId;
        this.orderItemName = productName;
        this.eventType = eventType;
        this.price = salePrice;
        this.waitingTime = LocalDateTime.now().plusDays(14);
    }

    public enum EventType{
        수수료,
        판매_대금
    }

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember sender;

    @ManyToOne(fetch = FetchType.LAZY)
    private PayoutMember reciver;

    private int orderId;
    private String orderItemName;

    @Enumerated(EnumType.STRING)
    private PayoutCandidateItem.EventType eventType;
    private long price;

    private LocalDateTime waitingTime;
    private boolean isMoved = false;


}
