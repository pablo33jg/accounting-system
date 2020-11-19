package com.pablo.cuentas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Calendar;
import java.util.Objects;

@Entity
@Table(name = "Cuentas")
@Builder
@Getter
@Setter
@IdClass(CuentasPk.class)
public class Cuentas {

    @Tolerate public Cuentas(){}

    @JsonIgnore
    public CuentasPk getPk(){
        return CuentasPk.builder().cuenta(cuenta).empresaId(empresaId).build();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cuentas cuentas = (Cuentas) o;
        return Objects.equals(cuenta, cuentas.cuenta) &&
                Objects.equals(empresaId, cuentas.empresaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cuenta, empresaId);
    }

    @Id
    @Column(name = "Cuenta")
    @NotNull
    @Size(min = 9, max = 20)
    private String cuenta;

    @Id
    @Column(name = "Empresaid")
    @NotNull
    private Integer empresaId;

    @Column(name = "Nombre")
    @NotNull
    private String nombre;

    // 1 -- Deudora
    // 2 -- Acreedora
    @NotNull
    @Max(2)
    @Min(1)
    @NotNull
    @Column(name = "Naturaleza")
    private Integer naturaleza;

    //@NotNull
    //@Size(min = 9, max = 20)
    @Column(name = "Cuentapadre")
    private String cuentaPadre;

    @Column(name = "Esinicial")
    @NotNull
    private Boolean esInicial;

    @Column(name = "Esdetalle")
    @NotNull
    private Boolean esDetalle;

    @Column(name = "Esderesultados")
    @NotNull
    private Boolean esDeResultados;

    @Column(name = "Codigosat")
    private String codigoSat;

    @Column(name = "Creadoporid")
    private Integer creadoPorId;

    @Column(name = "Fechacreacion")
    private Calendar fechaCreacion;

    @Column(name = "Actualizadoporid")
    private Integer actualizadoPorId;

    @Column(name = "Fechaactualizacion")
    private Calendar fechaActualizacion;
}
