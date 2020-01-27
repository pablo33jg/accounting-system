package com.pablo.polizas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;

@Entity
@Table(name = "Polizas")
@Builder
@Getter
@Setter
@IdClass(PolizasPk.class)
public class Polizas {

    @Tolerate public Polizas(){}

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Id
    @Column(name = "Tipo")
    private String tipo;

    @Id
    @Column(name = "Numero")
    private Integer numero;

    @Id
    @Column(name = "Ejercicio")
    private Integer ejercicio;

    @Id
    @Column(name = "Periodo")
    private Integer periodo;

    @Column(name = "Poliza")
    private String poliza;

    @Column(name = "Concepto")
    private String concepto;
}
