package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

import java.io.Serializable;

@Builder
@Getter
public class ConsecutivosPk implements Serializable {

    @Tolerate public ConsecutivosPk(){}

    private Integer empresaId;
    private Integer tipoId;
    private Integer ejercicio;
    private Integer periodo;
}
