package com.back.shared.payout.dto;

import com.back.standard.modelType.HasModelTypeCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PayoutDto implements HasModelTypeCode {
    private final int reciverId;
    private final long totalPrice;
    private final int payoutId;

    public String getModelTypeCode(){
        return "Payout";
    }

}
