package com.pablo.saldos.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;

@Entity
@Table(name = "Saldos")
@Builder
@Getter
@Setter
@IdClass(SaldosPk.class)
public class Saldos {

    @Tolerate public Saldos() {}

    public SaldosPk getPk(){
        return SaldosPk.builder().cuenta(cuenta).ejercicio(ejercicio).periodo(periodo).build();
    }

    @Id
    @Column(name = "Cuenta")
    private String cuenta;

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Id
    @Column(name = "Ejercicio")
    private Integer ejercicio;

    //Periodo 0 es el saldo inicial de cada ejercicio
    @Id
    @Column(name = "Periodo")
    private Integer periodo;

    @Column(name = "Cargo")
    private Double cargo;

    @Column(name = "Abono")
    private Double abono;
}
