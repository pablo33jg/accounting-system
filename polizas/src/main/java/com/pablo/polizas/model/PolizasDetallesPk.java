package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Builder
@Getter
@ToString
public class PolizasDetallesPk implements Serializable {

    @Tolerate public PolizasDetallesPk(){}

    private Integer empresaId;
    private Integer tipoId;
    private Integer numero;
    private Integer ejercicio;
    private Integer periodo;
    private Integer consecutivo;
}
