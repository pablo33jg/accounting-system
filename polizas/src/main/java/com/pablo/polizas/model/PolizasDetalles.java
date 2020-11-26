package com.pablo.polizas.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Calendar;

@Entity
@Table(name = "Polizasdetalles")
@Builder
@Getter
@Setter
@IdClass(PolizasDetallesPk.class)
public class PolizasDetalles {

    @Tolerate public PolizasDetalles(){}

    @JsonIgnore
    public PolizasDetallesPk getPk(){
        return PolizasDetallesPk.builder()
                .empresaId(empresaId)
                .tipoId(tipoId)
                .numero(numero)
                .consecutivo(consecutivo).build();
    }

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

    @Column(name = "Fecha")
    //@JsonFormat(shape= JsonFormat.Shape.STRING, pattern="yyyy-mm-ddThh:mm:ss", timezone = "America/Mexico_City")
    @JsonDeserialize(using = CustomJsonDateDeserializer.class, as = LocalDateTime.class)
    @JsonSerialize(using = CustomJsonDateSerializer.class, as = LocalDateTime.class)
    private LocalDateTime fecha;

    @Column(name = "Poliza")
    private String poliza;

    @ManyToOne(targetEntity = Polizas.class)
    @JoinColumns({
            @JoinColumn(name = "Empresaid", referencedColumnName = "Empresaid", insertable = false, updatable = false),
            @JoinColumn(name = "Tipoid", referencedColumnName = "Tipoid", insertable = false, updatable = false),
            @JoinColumn(name = "Numero", referencedColumnName = "Numero", insertable = false, updatable = false),
            @JoinColumn(name = "Ejercicio", referencedColumnName = "Ejercicio", insertable = false, updatable = false),
            @JoinColumn(name = "Periodo", referencedColumnName = "Periodo", insertable = false, updatable = false)
    })
    @JsonIgnore
    private Polizas polizaId;

    @Column(name = "Periodo")
    private Integer periodo;

    @Column(name = "Cuenta")
    private String cuenta;

    @Column(name = "Departamentoid")
    private Integer departamentoId;

    @Column(name = "Uuid")
    private String uuid;

    @Column(name = "Cargo")
    private Double cargo;

    @Column(name = "Abono")
    private Double abono;
}
