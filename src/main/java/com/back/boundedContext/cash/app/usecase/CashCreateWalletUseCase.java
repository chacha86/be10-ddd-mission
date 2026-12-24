package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.global.rsData.RsData;
import com.back.shared.Cash.dto.CashMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashCreateWalletUseCase {
    private final CashWalletRepository cashWalletRepository;

    public RsData<CashWallet> create(CashMemberDto cashMemberDto){
        CashWallet cashWallet = cashWalletRepository.save(new CashWallet(
                new CashMember(
                        cashMemberDto.getId(),
                        cashMemberDto.getCreateDate(),
                        cashMemberDto.getModifyDate(),
                        cashMemberDto.getUsername(),
                        "",
                        cashMemberDto.getNickname(),
                        cashMemberDto.getActivityScore()
                )
        ));
        return new RsData<>("201-4", "회원 지갑이 생성되었습니다.", cashWallet);
    }
}
