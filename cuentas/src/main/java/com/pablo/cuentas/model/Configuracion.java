package com.pablo.cuentas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Configuracion")
@Builder
@Getter
@Setter
public class Configuracion {

    @Tolerate public Configuracion(){}

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Column(name = "Formatocuenta")
    private String formato;

    @Column(name = "Length")
    private Integer length;
}
