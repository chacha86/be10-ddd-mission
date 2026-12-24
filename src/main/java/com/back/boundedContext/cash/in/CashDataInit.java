package com.back.boundedContext.cash.in;

import com.back.boundedContext.cash.app.CashFacade;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class CashDataInit {

    private final CashFacade cashFacade;
    private final CashDataInit self;

    public CashDataInit(
            CashFacade cashFacade,
            @Lazy CashDataInit self
    ) {
        this.cashFacade = cashFacade;
        this.self = self;
    }

    @Bean
    public ApplicationRunner cashDataInitApplicationRunner() {
        return args -> self.makeBaseCredits();
    }

    @Transactional
    public void makeBaseCredits() {
        CashMember user1 = cashFacade.findMemberByUsername("user1")
                .orElseThrow();

        CashMember user2 = cashFacade.findMemberByUsername("user2")
                .orElseThrow();

        Wallet user1Wallet = cashFacade.findWalletByHolder(user1)
                .orElseThrow();

        Wallet user2Wallet = cashFacade.findWalletByHolder(user2)
                .orElseThrow();

        if (user1Wallet.hasBalance()) {
            return;
        }

        user1Wallet.chargeByBankTransfer(150_000);
        user1Wallet.chargeByBankTransfer(100_000);
        user1Wallet.chargeByBankTransfer(50_000);

        user2Wallet.chargeByBankTransfer(150_000);
    }
}