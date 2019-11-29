package com.pablo.empresas.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.Calendar;
import java.util.Objects;

@Entity
@Table(name = "Empresas")
@Builder
@Getter
@Setter
public class Empresas {

    @Tolerate
    public Empresas(){}

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Nombre")
    @NotNull
    private String nombre;

    @Column(name = "Rfc")
    @NotNull
    private String rfc;

    @Column(name = "Partnerid")
    @NotNull
    private Integer partnerId;

    //1 - Moral
    //2 - Fisica
    @Column(name = "Tipopersona")
    @NotNull
    @Max(2)
    @Min(1)
    private Integer tipoPersona;

    @Column(name = "Regimenfiscalid")
    private Integer regimenFiscalId;

    @Column(name = "Creadoporid")
    private Integer creadoPorId;

    @Column(name = "Fechacreacion")
    private Calendar fechaCreacion;

    @Column(name = "Actualizadoporid")
    private Integer actualizadoPorId;

    @Column(name = "Fechaactualizacion")
    private Calendar fechaActualizacion;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Empresas empresas = (Empresas) o;
        return Objects.equals(id, empresas.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
