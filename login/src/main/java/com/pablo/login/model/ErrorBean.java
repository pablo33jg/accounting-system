package com.pablo.login.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

@Builder
@Getter
public class ErrorBean {

    @Tolerate
    public ErrorBean(){}

    private String code;
    private String message;
}
