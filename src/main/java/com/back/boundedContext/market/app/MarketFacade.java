package com.back.boundedContext.market.app;

import com.back.boundedContext.cash.app.usecase.CashPayoutPaymentUseCase;
import com.back.boundedContext.market.app.usecase.*;
import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.domain.Product;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberDto;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.dto.OrderItemDto;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MarketFacade {
    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final MarketSaveProductUseCase marketSaveProductUseCase;
    private final MarketSupport marketSupport;
    private final MarketCreateCartUseCase marketCreateCartUseCase;
    private final MarketCreateOrderUseCase marketCreateOrderUseCase;
    private final MarketOrderRequestPaymentUseCase marketOrderRequestPaymentUseCase;
    private final MarketOrderFailedUseCase marketOrderFailedUseCase;
    private final MarketOrderSuccessUseCase marketOrderSuccessUseCase;
    private final CashPayoutPaymentUseCase cashPayoutPaymentUseCase;

    @Transactional
    public RsData<MarketMember> syncMember(MemberDto memberDto){
        return marketSyncMemberUseCase.syncMember(memberDto);
    }

    @Transactional
    public long productsCount(){
        return marketSupport.count();
    }

    @Transactional
    public MarketMember findMemberByUsername(String username){
        return marketSupport.findMemberByUsername(username);
    }

    @Transactional
    public Product createProduct(PostDto postDto, long price){
        return marketSaveProductUseCase.save(postDto, price);
    }

    @Transactional
    public RsData<Cart> createCart(MarketMemberDto memberDto){
        return marketCreateCartUseCase.create(memberDto);
    }

    @Transactional
    public Product findProductById(int id){
        return marketSupport.findProductById(id);
    }

    @Transactional(readOnly = true)
    public Cart findCartByMarketMember(MarketMember member){
        return marketSupport.findCartByMarketMember(member);
    }

    @Transactional(readOnly = true)
    public long ordersCount(){
        return marketSupport.countOrders();
    }

    @Transactional
    public RsData<Order> createOrder(Cart cart){
        return marketCreateOrderUseCase.create(cart);
    }

    @Transactional
    public Order findOrderById(int id){
        return marketSupport.findOrderById(id);
    }

    @Transactional
    public void requestPayment(Order order, long payment){
        marketOrderRequestPaymentUseCase.requestPayment(order, payment);
    }

    @Transactional
    public void failedPayment(MarketOrderDto dto){
        marketOrderFailedUseCase.handle(dto);
    }

    @Transactional
    public void successPayment(MarketOrderDto dto){
        marketOrderSuccessUseCase.handle(dto);
    }

    @Transactional
    public List<OrderItemDto> getOrderItems(int id){
        return marketSupport.getOrderItems(id);
    }




}
