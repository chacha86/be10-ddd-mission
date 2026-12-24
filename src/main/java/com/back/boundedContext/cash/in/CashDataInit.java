package com.back.boundedContext.cash.in;

import com.back.boundedContext.cash.app.CashMemberFacade;
import com.back.boundedContext.cash.app.CashWalletFacade;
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
    private final CashWalletFacade cashWalletFacade;
    private final CashMemberFacade cashMemberFacade;

    public CashDataInit(
            @Lazy CashDataInit self,
            CashWalletFacade cashWalletFacade,
            CashMemberFacade cashMemberFacade
    ) {
        this.self = self;
        this.cashWalletFacade = cashWalletFacade;
        this.cashMemberFacade = cashMemberFacade;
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
        CashMember user1Member = cashMemberFacade.findByUsername("user1").get();
        CashMember user2Member = cashMemberFacade.findByUsername("user2").get();

        Wallet user1Wallet = cashWalletFacade.findByHolder(user1Member);
        Wallet user2Wallet = cashWalletFacade.findByHolder(user2Member);

        user1Wallet.credit(BigDecimal.valueOf(100_000L));
        user1Wallet.credit(BigDecimal.valueOf(150_000L));
        user1Wallet.credit(BigDecimal.valueOf(50_000L));

        user2Wallet.credit(BigDecimal.valueOf(150_000L));
    }
}