package com.pablo.cuentas.model;

import lombok.*;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Getter
@Setter
@Builder
@ToString
public class CuentasPk implements Serializable {

    @Tolerate
    public CuentasPk() {}

    private String cuenta;

    private Integer empresaId;
}
