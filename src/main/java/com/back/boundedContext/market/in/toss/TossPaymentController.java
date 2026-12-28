package com.back.boundedContext.market.in.toss;

import com.back.boundedContext.market.app.facade.MarketFacade;
import com.back.boundedContext.market.app.usecase.order.command.PaymentConfirmCommand;
import com.back.boundedContext.market.app.usecase.order.response.PaymentConfirmationResult;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/market/orders")
public class TossPaymentController {

    private final MarketFacade marketFacade;

    @CrossOrigin(
            origins = {
                    "https://cdpn.io",
                    "https://codepen.io"
            },
            allowedHeaders = "*",
            methods = {RequestMethod.POST}
    )
    @PostMapping("/{orderId}/payment/confirm/by/tossPayments")
    public RsData<PaymentConfirmationResult> confirm(
            @PathVariable int orderId,
            @RequestBody PaymentConfirmCommand request
    ) {

        log.info("---------");
        log.info("orderId = " + orderId);
        log.info(request.paymentKey());
        PaymentConfirmationResult result = marketFacade.requestTossPayment(orderId, request);

        return new RsData<>("201-1", result.getMessage(), result);
    }
}
