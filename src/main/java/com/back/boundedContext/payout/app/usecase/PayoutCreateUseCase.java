package com.back.boundedContext.payout.app.usecase;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayoutCreateUseCase {

    public void create(PayoutMemberDto dto){
        System.out.println("createPayout.payee:" + dto.getId());
    }
}
