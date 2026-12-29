package com.back.boundedContext.cash.in;

import com.back.boundedContext.cash.app.facade.CashFacade;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.EventType;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.cash.domain.Entry;
import com.back.shared.ModelTypeCodes;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Configuration
public class CashDataInit {
    private final CashDataInit self;
    private final CashFacade cashFacade;

    public CashDataInit(
            @Lazy CashDataInit self,
            CashFacade cashFacade
    ) {
        this.self = self;
        this.cashFacade = cashFacade;
    }

    @Order(3)
    @Bean
    public ApplicationRunner baseInitCashDataRunner() {
        return args -> {
            self.creditCash();
        };
    }

    @Transactional
    public void creditCash() {
        CashMember user1Member = cashFacade.findByUsername("user1").get();
        CashMember user2Member = cashFacade.findByUsername("user2").get();

        Wallet user1Wallet = cashFacade.findByHolder(user1Member).get();
        Wallet user2Wallet = cashFacade.findByHolder(user2Member).get();

        user1Wallet.credit(Entry.builder()
                .eventType(EventType.CREDIT_PG_TOSS)
                .amount(BigDecimal.valueOf(150_000L))
                .relTypeCode(ModelTypeCodes.CASH_MEMBER)
                .relId(user1Member.getId())
                .build());

        user1Wallet.credit(Entry.builder()
                .eventType(EventType.CREDIT_PG_TOSS)
                .amount(BigDecimal.valueOf(100_000L))
                .relTypeCode(ModelTypeCodes.CASH_MEMBER)
                .relId(user1Member.getId())
                .build());

        user1Wallet.credit(Entry.builder()
                .eventType(EventType.CREDIT_PG_TOSS)
                .amount(BigDecimal.valueOf(50_000L))
                .relTypeCode(ModelTypeCodes.CASH_MEMBER)
                .relId(user1Member.getId())
                .build());

        user2Wallet.credit(Entry.builder()
                .eventType(EventType.CREDIT_PG_TOSS)
                .amount(BigDecimal.valueOf(150_000L))
                .relTypeCode(ModelTypeCodes.CASH_MEMBER)
                .relId(user2Member.getId())
                .build());
    }
}