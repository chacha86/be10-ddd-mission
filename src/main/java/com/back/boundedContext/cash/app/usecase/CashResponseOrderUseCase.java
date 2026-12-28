package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashLog;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.shared.cash.event.CashResponseFailedOrderEvent;
import com.back.shared.cash.event.CashResponseSuccessOrderEvent;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashResponseOrderUseCase {

    private final CashMemberRepository cashMemberRepository;
    private final CashWalletRepository cashWalletRepository;
    private final EventPublisher eventPublisher;
    private final CashSupport cashSupport;

    public void responseOrder(MarketOrderDto dto){
        CashWallet buyerWallet = cashSupport.findWalletByHolderId(dto.getBuyerId()).get();
        CashWallet holderWallet = cashSupport.findHoldingWallet().get();

        if(dto.getPayment() > 0){
            buyerWallet.credit(
                    dto.getPayment(),
                    CashLog.EventType.충전__PG결제_토스페이먼츠,
                    "Order",
                    dto.getId()
            );
        }
        boolean canPay = buyerWallet.getBalance() >= dto.getSalePrice();

        if(canPay){
            buyerWallet.debit(
                    dto.getSalePrice(),
                    CashLog.EventType.사용__주문결제,
                    dto.getModelTypeCode(),
                    dto.getId());

            holderWallet.credit(
                    dto.getSalePrice(),
                    CashLog.EventType.임시보관__주문결제,
                    dto.getModelTypeCode(),
                    dto.getId()
            );

            eventPublisher.publish(new CashResponseSuccessOrderEvent(dto));
        }else{

            eventPublisher.publish(new CashResponseFailedOrderEvent(
                    "401-1",
                    "잔액이 부족합니다.",
                    dto
            ));
        }


    }
}
