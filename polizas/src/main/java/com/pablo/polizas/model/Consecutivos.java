package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;

@Entity
@Table(name = "Consecutivos")
@Builder
@Getter
@Setter
@IdClass(ConsecutivosPk.class)
public class Consecutivos {

    @Tolerate public Consecutivos() {}

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Id
    @Column(name = "Tipoid")
    private Integer tipoId;

    @Id
    @Column(name = "Ejercicio")
    private Integer ejercicio;

    @Id
    @Column(name = "Periodo")
    private Integer periodo;

    @Column(name = "Consecutivo")
    private Integer consecutivo;
}
