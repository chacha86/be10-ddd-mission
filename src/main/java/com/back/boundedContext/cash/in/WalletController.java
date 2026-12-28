package com.back.boundedContext.cash.in;


import com.back.boundedContext.cash.app.CashFacade;
import com.back.shared.cash.dto.WalletDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cash/wallets")
public class WalletController {

    private final CashFacade cashFacade;

    @GetMapping("/by-holder/{holderId}")
    public WalletDto getWallet(@PathVariable int holderId){
        return cashFacade.findWalletById(holderId);
    }
}
