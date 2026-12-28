package com.back.boundedContext.cash.in;

import com.back.boundedContext.cash.app.facade.CashFacade;
import com.back.shared.cash.dto.WalletInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cash/wallets")
@RequiredArgsConstructor
public class ApiV1WalletController {

    private final CashFacade cashFacade;

    @GetMapping("/by-holder/{holderId}")
    public WalletInfo getItemByHolder(
            @PathVariable int holderId
    ) {
        return cashFacade.findWalletByHolderId(holderId);
    }

}
