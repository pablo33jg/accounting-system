package com.pablo.saldos.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Builder
@Getter
public class SaldosPk implements Serializable {

    @Tolerate public SaldosPk() {}

    private Integer ejercicio;
    private Integer periodo;
    private String cuenta;
    private Integer empresaId;
}
