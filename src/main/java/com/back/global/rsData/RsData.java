package com.back.global.rsData;

import com.back.standard.resultType.ResultType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RsData<T> implements ResultType {
    private String resultCode;
    private String msg;
    private T data;

    // 쓰기 작업에서는 데이터가 없을 경우가 많다.
//    public RsData(String resultCode, String msg) {
//        this.resultCode = resultCode;
//        this.msg = msg;
//    }

    // 읽는 작업에는 데이터를 넣는 경우가 많다.
    public RsData(String resultCode, String msg) {
        this(resultCode, msg, null);
    }
}
