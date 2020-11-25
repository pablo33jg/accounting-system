package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

@Builder
@Getter
public class TiposPolizasBean {

    @Tolerate public TiposPolizasBean(){}

    private Integer tipoId;
    private Integer empresaId;
    private String tipo;
    private String descripcion;
}
