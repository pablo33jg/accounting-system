package com.pablo.cuentas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Getter
@Setter
@Builder
public class CuentasPk implements Serializable {

    @Tolerate
    public CuentasPk() {}

    private String cuenta;

    private Integer empresaId;
}
