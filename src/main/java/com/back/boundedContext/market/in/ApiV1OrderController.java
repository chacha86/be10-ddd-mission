package com.back.boundedContext.market.in;

import com.back.boundedContext.market.app.facade.MarketFacade;
import com.back.boundedContext.market.in.dto.ConfirmPaymentRequest;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.OrderItemInfo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/market/orders")
@RequiredArgsConstructor
public class ApiV1OrderController {

    private final MarketFacade marketFacade;

    @CrossOrigin(
            origins = {
                    "https://cdpn.io",
                    "https://codepen.io"
            },
            methods = RequestMethod.POST
    )
    @PostMapping("/{id}/payment/confirm/by/tossPayments")
    public RsData<Void> confirmPayment(
            @PathVariable int id,
            @Valid @RequestBody ConfirmPaymentRequest request
    ) {
        marketFacade.confirmPayment(
                id,
                request.paymentKey(),
                request.orderId(),
                request.amount()
        );

        return new RsData<>(
                "202-1",
                "결제 프로세스가 시작되었습니다."
        );
    }

    @GetMapping("/{id}/items")
    public List<OrderItemInfo> getItems(@PathVariable int id) {

        return marketFacade.getOrderItems(id);
    }
}
