package com.back.boundedContext.cash.domain;

import com.back.global.jpa.entity.BaseEntity;
import com.back.global.jpa.entity.BaseManualIdAndTime;
import com.back.shared.cash.dto.WalletDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;

@Entity
@Table(name = "CASH_WALLET")
@NoArgsConstructor
@Getter
public class Wallet extends BaseManualIdAndTime {

    @ManyToOne(fetch = FetchType.LAZY)
    private CashMember holder;

    @Getter
    private long balance;

    @OneToMany(mappedBy = "wallet", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
    private List<CashLog> cashLogs = new ArrayList<>();


    public Wallet(CashMember holder) {
        super(holder.getId());
        this.holder = holder;
    }

    public WalletDto toDto() {
        return new WalletDto(
                getId(),
                getCreateDate(),
                getModifyDate(),
                holder.getId(),
                holder.getUsername(),
                balance
        );
    }

    public boolean hasBalance() {
        return balance > 0;
    }

    /**
     * 모든 credit 호출은 이 메서드에서 잔액을 한 번 늘리고 거래 내역을 남깁니다.
     *
     * @param amount 입금액
     * @param eventType 거래 유형
     * @param relTypeCode 거래와 관련된 객체의 종류 (예: CashMember)
     * @param relId 해당 객체의 ID
     */
    public void credit(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        balance += amount;

        addCashLog(amount, eventType, relTypeCode, relId);
    }

    /**
     * 관련 객체에서 타입과 ID를 꺼내 인자가 4개인 credit에 입금을 위임합니다.
     */
    public void credit(long amount, CashLog.EventType eventType, BaseEntity rel) {
        credit(amount, eventType, rel.getModelTypeCode(), rel.getId());
    }

    /**
     * 무통장 입금처럼 관련 객체를 따로 지정하지 않으면 지갑 소유자(holder)를
     * 인자가 3개인 credit에 관련 객체로 전달합니다.
     */
    public void credit(long amount, CashLog.EventType eventType) {
        credit(amount, eventType, holder);
    }

    /**
     * 모든 debit 호출은 이 메서드에서 잔액을 한 번 차감하고 거래 내역을 남깁니다.
     * 차감액은 양수로 받아 거래 내역에 음수로 기록합니다.
     *
     * @param amount 차감액
     * @param eventType 거래 유형
     * @param relTypeCode 거래와 관련된 객체의 종류 (예: Order)
     * @param relId 해당 객체의 ID
     */
    public void debit(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        balance -= amount;

        addCashLog(-amount, eventType, relTypeCode, relId);
    }

    /**
     * 관련 객체에서 타입과 ID를 꺼내 인자가 4개인 debit에 차감을 위임합니다.
     */
    public void debit(long amount, CashLog.EventType eventType, BaseEntity rel) {
        debit(amount, eventType, rel.getModelTypeCode(), rel.getId());
    }

    /**
     * 관련 객체를 따로 지정하지 않으면 지갑 소유자(holder)를
     * 인자가 3개인 debit에 관련 객체로 전달합니다.
     */
    public void debit(long amount, CashLog.EventType eventType) {
        debit(amount, eventType, holder);
    }

    /**
     * 이번 거래의 변동 금액(amount)과 거래 직후 잔액(balance)을 함께 기록합니다.
     */
    private CashLog addCashLog(long amount, CashLog.EventType eventType, String relTypeCode, int relId) {
        CashLog cashLog = new CashLog(
                eventType,
                relTypeCode,
                relId,
                holder,
                this,
                amount,
                balance
        );

        cashLogs.add(cashLog);

        return cashLog;
    }
}
