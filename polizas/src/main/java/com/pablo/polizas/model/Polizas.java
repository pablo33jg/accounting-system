package com.pablo.polizas.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;
import org.hibernate.validator.constraints.EAN;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.List;

@Entity
@Table(name = "Polizas")
@Builder
@Getter
@Setter
@IdClass(PolizasPk.class)
public class Polizas {

    @Tolerate public Polizas(){}

    @JsonIgnore
    public PolizasPk getPk(){
        return PolizasPk.builder()
                .empresaId(empresaId)
                .ejercicio(ejercicio)
                .numero(numero)
                .periodo(periodo)
                .tipoId(tipoId).build();
    }

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Id
    @Column(name = "Tipoid")
    private Integer tipoId;

    @Id
    @Column(name = "numero")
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

    @Column(name = "Fecha")
    //@JsonFormat(shape= JsonFormat.Shape.STRING, pattern="yyyy-mm-ddThh:mm:ss", timezone = "America/Mexico_City")
    @JsonDeserialize(using = CustomJsonDateDeserializer.class, as = LocalDateTime.class)
    @JsonSerialize(using = CustomJsonDateSerializer.class, as = LocalDateTime.class)
    private LocalDateTime fecha;

    @Column(name = "Usuarioid")
    private Integer usuarioId;

    @Column(name = "Fechacreacion")
    @JsonDeserialize(using = CustomJsonDateDeserializer.class, as = LocalDateTime.class)
    @JsonSerialize(using = CustomJsonDateSerializer.class, as = LocalDateTime.class)
    private LocalDateTime fechaCreacion;

    @Column(name = "Usuariomodificacionid")
    private Integer usuarioModificacionId;

    @Column(name = "Fechamodificacion")
    //@JsonFormat(shape= JsonFormat.Shape.STRING, pattern="yyyy-mm-ddThh:mm:ss", timezone = "America/Mexico_City")
    @JsonDeserialize(using = CustomJsonDateDeserializer.class, as = LocalDateTime.class)
    @JsonSerialize(using = CustomJsonDateSerializer.class, as = LocalDateTime.class)
    private LocalDateTime fechaModificacion;

    @OneToMany(targetEntity = PolizasDetalles.class)
    @JoinColumns({
            @JoinColumn(name = "Empresaid", referencedColumnName = "Empresaid", insertable = false, updatable = false),
            @JoinColumn(name = "Tipoid", referencedColumnName = "Tipoid", insertable = false, updatable = false),
            @JoinColumn(name = "Numero", referencedColumnName = "Numero", insertable = false, updatable = false),
            @JoinColumn(name = "Ejercicio", referencedColumnName = "Ejercicio", insertable = false, updatable = false),
            @JoinColumn(name = "Periodo", referencedColumnName = "Periodo", insertable = false, updatable = false)
    })
    @NotNull
    @Size(min = 0)
    private List<PolizasDetalles> polizasDetalles;
}
