package com.back.boundedContext.cash.in.controller;

import com.back.boundedContext.cash.app.facade.CashFacade;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.global.rsData.RsData;
import com.back.shared.cash.dto.WalletDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/cash")
@RestController
@RequiredArgsConstructor
public class CashController {

    private final CashFacade cashFacade;


    @GetMapping("/wallets/by-holder/{walletId}")
    public RsData<WalletDto> findPostById(
            @PathVariable int walletId
    ) {
        WalletDto walletDto = cashFacade.findById(walletId)
                .map(Wallet::toDto)
                .orElseThrow(() -> new IllegalStateException("지갑이 없습니다. walletId = " + walletId));

        return new RsData(
                "202-1",
                "SUCCESS",
                walletDto);
    }
}
