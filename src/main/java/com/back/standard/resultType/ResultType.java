package com.back.standard.resultType;

public interface ResultType {
    String getResultCode();
    String getMessage();

    default <T>T getData() {
        return null;
    }
}
