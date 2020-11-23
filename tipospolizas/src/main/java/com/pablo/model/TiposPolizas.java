package com.pablo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

@Entity
@Table(name = "Tipospolizas")
@Builder
@Getter
@Setter
public class TiposPolizas {

    @Tolerate public TiposPolizas(){}

    @EmbeddedId
    @JsonIgnore
    TiposPolizasPk tiposPolizasPk;

    @Column(name = "Tipoid", insertable = false, updatable = false)
    private Integer tipoId;

    @Column(name = "Empresaid", insertable = false, updatable = false)
    @NotNull
    @Positive
    private Integer empresaId;

    @Column(name = "Tipo")
    @Size(max = 3)
    private String tipo;

    @Column(name = "Descripcion")
    @Size(min = 3, max = 60)
    private String descripcion;
}
