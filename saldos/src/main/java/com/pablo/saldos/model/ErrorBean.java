package com.pablo.saldos.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

@Builder
@Getter
public class ErrorBean {

    @Tolerate ErrorBean(){}

    private String code;
    private String message;
}
