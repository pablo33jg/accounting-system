package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;

@Entity
@Table(name = "Polizasdetalles")
@Builder
@Getter
@Setter
@IdClass(PolizasDetallesPk.class)
public class PolizasDetalles {

    @Tolerate public PolizasDetalles(){}

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Id
    @Column(name = "Tipoid")
    private Integer tipoId;

    @Id
    @Column(name = "Numero")
    private Integer numero;

    @Id
    @Column(name = "Consecutivo")
    private Integer consecutivo;

    @Column(name = "Ejercicio")
    private Integer ejercicio;

    @Column(name = "Periodo")
    private Integer periodo;

    @Column(name = "Cuenta")
    private String cuenta;

    @Column(name = "DepartamentoId")
    private Integer departamentoId;

    @Column(name = "Uuid")
    private String uuid;

    @Column(name = "Cargo")
    private Double cargo;

    @Column(name = "Abono")
    private Double abono;
}
