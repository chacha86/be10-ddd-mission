package com.back.global.rsData;

import com.back.standard.resultType.ResultType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RsData<T> implements ResultType {

    private final String resultCode;
    private final String msg;
    private final T data; //제너릭

    //데이터만 없어서 allargs로 못 받는 경우
    public RsData(String resultCode, String msg) {
        this.resultCode=resultCode;
        this.msg=msg;
        this.data=null;
    }
}
