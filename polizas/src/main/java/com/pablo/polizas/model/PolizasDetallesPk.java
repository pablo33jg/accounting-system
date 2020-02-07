package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Builder
@Getter
public class PolizasDetallesPk implements Serializable {

    @Tolerate public PolizasDetallesPk(){}

    private Integer empresaId;
    private Integer tipoId;
    private Integer numero;
    private Integer consecutivo;
}
