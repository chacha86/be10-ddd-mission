package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.domain.CashPolicy;
import com.back.boundedContext.cash.domain.Entry;
import com.back.boundedContext.cash.domain.EventType;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.shared.ModelTypeCodes;
import com.back.shared.payout.event.settlement.PayoutSettlementAmount;
import com.back.shared.payout.event.settlement.PayoutSettlementCategory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static com.back.boundedContext.cash.domain.EventType.*;
import static com.back.shared.payout.event.settlement.PayoutSettlementCategory.SALES_AMOUNT;
import static com.back.shared.payout.event.settlement.PayoutSettlementCategory.SALES_FEE;

@Service
@RequiredArgsConstructor
@Transactional
public class CashPayoutCompletedUseCase {

    private final CashSupport cashSupport;


    public void completePayout(int payoutId, int payeeId, List<PayoutSettlementAmount>  amounts) {
        Wallet holdingWallet = getWallet(CashPolicy.HOLDER_ID);
        Wallet payeeWallet = getWallet(payeeId);

        for (PayoutSettlementAmount settlement : amounts) {
            holdingWallet.debit(payoutEntry(debitType(settlement.category()), settlement.amount(), payoutId));
            payeeWallet.credit(payoutEntry(creditType(settlement.category()), settlement.amount(), payoutId));
        }
    }

    private Wallet getWallet(int memberId) {
        return cashSupport
                .findById(memberId)
                .orElseThrow(() -> new IllegalStateException("지갑이 없습니다. cashMemberId = " + memberId));
    }

    private Entry payoutEntry(EventType eventType, long amount, int payoutId) {
        return Entry.builder()
                .eventType(eventType)
                .amount(BigDecimal.valueOf(amount))
                .relTypeCode(ModelTypeCodes.PAYOUT)
                .relId(payoutId)
                .build();
    }

    private EventType creditType(PayoutSettlementCategory category) {
        return switch (category) {
            case SALES_FEE -> CREDIT_PAYOUT_SALES_FEE;
            case SALES_AMOUNT -> CREDIT_PAYOUT_SALES_AMOUNT;
        };
    }

    private EventType debitType(PayoutSettlementCategory category) {
        return switch (category) {
            case SALES_FEE -> DEBIT_PAYOUT_SALES_FEE;
            case SALES_AMOUNT -> DEBIT_PAYOUT_SALES_AMOUNT;
        };
    }
}
