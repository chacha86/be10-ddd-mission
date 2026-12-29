package com.back.practice;

import com.back.boundedContext.cash.domain.CashLog.EventType;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.domain.Product;
import com.back.global.config.GlobalConfig;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * 약점 보완 연습. 테스트는 고치지 말고 CashWallet, Order만 고쳐서 통과시킨다.
 * 질문: 이 규칙에 필요한 값은 누가 가지고 있는가? 그 객체가 규칙을 지킨다.
 */
class WeakPointPracticeTest {
    private final List<Object> events = new ArrayList<>();
    private EventPublisher originalPublisher;

    @BeforeEach
    void setUp() {
        originalPublisher = GlobalConfig.getEventPublisher();
        new GlobalConfig().setEventPublisher(new EventPublisher(events::add));
    }

    @AfterEach
    void tearDown() {
        new GlobalConfig().setEventPublisher(originalPublisher);
    }

    @Test
    @DisplayName("1. 잔액보다 많이 출금하면 거절하고 잔액은 그대로다")
    void rejectOverdraft() {
        CashWallet wallet = walletWith(10_000);

        assertThrows(DomainException.class, () -> wallet.debit(10_001, EventType.사용__주문결제));
        assertEquals(10_000, wallet.getBalance());
    }

    @Test
    @DisplayName("2. 음수 금액은 충전도 출금도 거절한다")
    void rejectNegativeAmount() {
        CashWallet wallet = walletWith(10_000);

        assertThrows(DomainException.class, () -> wallet.credit(-5_000, EventType.충전__무통장입금));
        assertThrows(DomainException.class, () -> wallet.debit(-5_000, EventType.사용__주문결제));
        assertEquals(10_000, wallet.getBalance());
    }

    @Test
    @DisplayName("3. 결제 진행 중인 주문은 결제를 다시 요청할 수 없다")
    void rejectRequestWhileInProgress() {
        Order order = order();
        order.requestPayment();

        assertThrows(DomainException.class, order::requestPayment);
    }

    @Test
    @DisplayName("4. 이미 결제된 주문은 결제를 다시 요청할 수 없다")
    void rejectRequestAfterPaid() {
        Order order = order();
        order.requestPayment();
        order.completePayment(0);

        assertThrows(DomainException.class, order::requestPayment);
    }

    @Test
    @DisplayName("5. 완료 처리가 두 번 와도 결제 완료 이벤트는 한 번만 나간다")
    void publishCompletedEventOnce() {
        Order order = order();
        order.requestPayment();

        order.completePayment(0);
        try {
            order.completePayment(0);
        } catch (DomainException ignored) {
            // 예외로 막아도 되고, 조용히 무시해도 된다. 어느 쪽이 맞을지 이유를 정해 보자.
        }

        assertEquals(1, events.size());
    }

    private CashWallet walletWith(long balance) {
        LocalDateTime now = LocalDateTime.now();
        CashWallet wallet = new CashWallet(new CashMember(4, now, now, "user1", "유저1", 0));
        wallet.credit(balance, EventType.충전__무통장입금);
        return wallet;
    }

    private Order order() {
        LocalDateTime now = LocalDateTime.now();
        MarketMember member = new MarketMember(4, now, now, "user1", "유저1", 0);
        Cart cart = new Cart(member);
        cart.addItem(new Product(member, "Post", 1, "상품", "내용", 10_000, 10_000));
        return new Order(cart);
    }
}
