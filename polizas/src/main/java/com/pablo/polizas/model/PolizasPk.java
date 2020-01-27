package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Builder
@Getter
public class PolizasPk implements Serializable {

    @Tolerate public PolizasPk(){}

    private Integer empresaId;
    private String tipo;
    private Integer numero;
    private Integer ejercicio;
    private Integer periodo;
}
