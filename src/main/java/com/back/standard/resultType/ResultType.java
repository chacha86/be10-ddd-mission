package com.back.standard.resultType;

public interface ResultType {
    String getResultCode();

    String getResultMessage();

    default <T> T getData() {
        return null;
    }
}