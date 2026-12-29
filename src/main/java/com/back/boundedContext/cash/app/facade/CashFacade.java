package com.back.boundedContext.cash.app.facade;

import com.back.boundedContext.cash.app.CashSupport;
import com.back.boundedContext.cash.app.useCase.CashCompleteOrderPaymentUseCase;
import com.back.boundedContext.cash.app.useCase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.useCase.CashSyncMemberUseCase;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.shared.cash.dto.CashMemberDto;
import com.back.shared.market.dto.OrderDto;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CashFacade {

  private final CashCreateWalletUseCase cashCreateWalletUseCase;
  private final CashSyncMemberUseCase cashSyncMemberUseCase;
  private final CashCompleteOrderPaymentUseCase cashCompleteOrderPaymentUseCase;
  private final CashSupport cashSupport;

  @Transactional
  public CashMember syncMember(MemberDto memberDto) {
    CashMember cashMember = new CashMember(
        memberDto.getId(),
        memberDto.getCreateDate(),
        memberDto.getModifyDate(),
        memberDto.getUsername(),
        "",
        memberDto.getNickname(),
        memberDto.getActivityScore()
    );

    return cashSyncMemberUseCase.syncMember(memberDto);
  }

  @Transactional
  public Wallet createWallet(CashMemberDto holder) {

    return cashCreateWalletUseCase.createWallet(holder);
  }

  @Transactional(readOnly = true)
  public Optional<CashMember> findMemberByUsername(String username) {
    return cashSupport.findMemberByUsername(username);
  }

  @Transactional(readOnly = true)
  public Optional<Wallet> findWalletByHolder(CashMember holder) {
    return cashSupport.findWalletByHolder(holder);
  }

  @Transactional
  public void completeOrderPayment(OrderDto order, long pgPaymentAmount) {
    cashCompleteOrderPaymentUseCase.completeOrderPayment(order, pgPaymentAmount);
  }

  @Transactional(readOnly = true)
  public Optional<Wallet> findWalletByHolderId(int holderId) {
    return cashSupport.findWalletByHolderId(holderId);
  }
}
