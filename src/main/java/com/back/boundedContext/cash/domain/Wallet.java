package com.back.boundedContext.cash.domain;

import com.back.global.exception.DomainException;
import com.back.shared.member.domain.BaseManualIdAndTime;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "CASH_WALLET")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Wallet extends BaseManualIdAndTime {

    @ManyToOne(fetch = LAZY)
    private CashMember holder;

    private long balance;

    @OneToMany(mappedBy = "wallet", cascade = CascadeType.PERSIST)
    private List<CashLog> cashLogs = new ArrayList<>();

    public Wallet(CashMember holder) {
        super(holder.getId());
        this.holder = holder;
    }

    public void chargeByBankTransfer(long amount) {
        credit(amount, CashEventType.CHARGE_BANK_TRANSFER,
                holder.getModelTypeCode(), holder.getId());
    }

    public void chargeByTossPayments(long amount, int paymentId) {
        credit(amount, CashEventType.CHARGE_TOSS_PAYMENTS,
                "Payment", paymentId);
    }

    public void withdrawByBankTransfer(long amount) {
        debit(amount, CashEventType.WITHDRAW_BANK_TRANSFER,
                holder.getModelTypeCode(), holder.getId());
    }

    public void payOrder(long amount, int orderId) {
        debit(amount, CashEventType.USE_ORDER_PAYMENT,
                "Order", orderId);
    }

    public List<CashLog> getCashLogs() {
        return Collections.unmodifiableList(cashLogs);
    }

    private void credit(long amount, CashEventType eventType,
                        String relTypeCode, int relId) {
        validateAmount(amount);

        balance = Math.addExact(balance, amount);

        addCashLog(amount, eventType, relTypeCode, relId);
    }

    private void debit(long amount, CashEventType eventType,
                       String relTypeCode, int relId) {
        validateAmount(amount);

        if (amount > balance) {
            throw new DomainException("d", "잔액이 부족합니다");
        }

        balance -= amount;

        addCashLog(-amount, eventType, relTypeCode, relId);
    }

    private void validateAmount(long amount) {
        if (amount <= 0) {
            throw new DomainException("d", "금액은 양수여야 합니다");
        }
    }

    private void addCashLog(long amount, CashEventType eventType,
                            String relTypeCode, int relId) {

        CashLog cashLog = new CashLog(
                this, amount, balance, eventType, relTypeCode, relId
        );

        cashLogs.add(cashLog);
    }

    public boolean hasBalance() {
        return balance > 0;
    }

    public boolean canPay(long amount) {
        return balance >= amount;
    }

    public void holdOrderPayment(long amount, int orderId) {
        credit(amount, CashEventType.HOLD_ORDER_PAYMENT,
                "Order", orderId);
    }

    public void chargeByTossPaymentsForOrder(long amount, int orderId) {
        credit(amount, CashEventType.CHARGE_TOSS_PAYMENTS,
                "Order", orderId);
    }
}