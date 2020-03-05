package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

import java.util.Calendar;

@Builder
@Getter
public class CuentasBean {

    @Tolerate public CuentasBean() {}

    private String cuenta;
    private Integer empresaId;
    private String nombre;
    private Integer naturaleza;
    private String cuentaPadre;
    private Boolean esInicial;
    private Boolean esDetalle;
    private Boolean esDeResultados;
    private String codigoSat;
    private Integer creadoPorId;
    private Calendar fechaCreacion;
    private Integer actualizadoPorId;
    private Calendar fechaActualizacion;
}
