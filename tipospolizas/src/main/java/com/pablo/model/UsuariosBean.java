package com.pablo.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import java.util.Calendar;

@Builder
@Getter
@Setter
public class UsuariosBean {

    @Tolerate
    UsuariosBean(){}

    private Integer id;

    private String nombre;

    private String userName;

    private String correoElectronico;

    private Integer rolId;

    private Integer empresaId;

    private Integer tipo;

    private Integer creadoPorId;

    private Calendar fechaCreacion;

    private Integer actualizadoPorId;

    private Calendar fechaActualizacion;
}
