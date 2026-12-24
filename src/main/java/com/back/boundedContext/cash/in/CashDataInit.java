package com.back.boundedContext.cash.in;

import com.back.boundedContext.cash.app.CashSupport;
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
    private final CashSupport cashSupport;

    public CashDataInit(
            @Lazy CashDataInit self,
            CashSupport cashSupport
    ) {
        this.self = self;
        this.cashSupport = cashSupport;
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
        CashMember user1Member = cashSupport.findByUsername("user1").get();
        CashMember user2Member = cashSupport.findByUsername("user2").get();

        Wallet user1Wallet = cashSupport.findByHolder(user1Member);
        Wallet user2Wallet = cashSupport.findByHolder(user2Member);

        user1Wallet.credit(BigDecimal.valueOf(100_000L));
        user1Wallet.credit(BigDecimal.valueOf(150_000L));
        user1Wallet.credit(BigDecimal.valueOf(50_000L));

        user2Wallet.credit(BigDecimal.valueOf(150_000L));
    }
}