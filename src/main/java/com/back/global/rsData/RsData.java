package com.back.global.rsData;

import com.back.standard.resultType.ResultType;
import lombok.Getter;

@Getter
public class RsData <T> implements ResultType {
    private String resultCode;
    private String msg;
    private T data;

    public RsData(String resultCode, String msg, T data){
        this.resultCode = resultCode;
        this.msg = msg;
        this.data = data;
    }

    public RsData(String resultCode, String msg){
        this(resultCode, msg, null);
    }
}
