package com.back.global.rsData;

import com.back.standard.ResultType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RsData<T> implements ResultType {

    private final String resultCode;
    private final String msg;
    private final T data;
}
