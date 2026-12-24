package com.back.boundedContext.cash.in;

import com.back.boundedContext.cash.app.facade.CashFacade;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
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

        Wallet user1Wallet = cashFacade.findByHolder(user1Member);
        Wallet user2Wallet = cashFacade.findByHolder(user2Member);

        user1Wallet.credit(BigDecimal.valueOf(100_000L));
        user1Wallet.credit(BigDecimal.valueOf(150_000L));
        user1Wallet.credit(BigDecimal.valueOf(50_000L));

        user2Wallet.credit(BigDecimal.valueOf(150_000L));
    }
}