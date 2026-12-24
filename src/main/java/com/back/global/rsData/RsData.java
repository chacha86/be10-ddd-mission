package com.back.global.rsData;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RsData<T> {
    private String resultCode;
    private String msg;
    private T data; // 어떤 형태로 올 지 모르니 제네릭으로 받음

    public RsData(String resultCode, String msg) { // data가 없을 경우
        this.resultCode = resultCode;
        this.msg = msg;
    }
}
