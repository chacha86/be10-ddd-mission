package com.back.global.dto;

import com.back.standard.resultType.ResultType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RsData<T> implements ResultType {
    private String resultCode;
    private String resultMessage;
    private T data;

    public RsData(String resultCode, String resultMessage) {
        this(resultCode, resultMessage, null);
    }
}
