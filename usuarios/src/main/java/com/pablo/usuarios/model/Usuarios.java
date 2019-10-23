package com.pablo.usuarios.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;
import org.hibernate.annotations.Type;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.ZonedDateTime;

@Entity
@Table(name = "Personas")
@Builder
@Getter
@Setter
public class Usuarios {

    @Tolerate
    public Usuarios(){}

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Username")
    @NotNull
    private String userName;

    @Column(name = "pwd")
    @JsonIgnore
    @NotNull
    private String pwd;

    @Column(name = "Authtoken")
    @JsonIgnore
    private String authToken;

    @Column(name = "Rolid")
    private Integer rolId;

    @Column( name = "Tokenexpires" )
    @Type(type = "org.jadira.usertype.dateandtime.threeten.PersistentZonedDateTime")
    protected ZonedDateTime tokenExpires;

    @Column(name = "Nombrecompleto")
    private String nombreCompleto;

    @Column(name = "Primernombre")
    private String primerNombre;

    @Column(name = "Segundonombre")
    private String segundoNombre;

    @Column(name = "Apellidopaterno")
    private String apellidoPaterno;

    @Column(name = "Apellidomaterno")
    private String apellidoMaterno;

    @Column(name = "Creadoporid")
    private Integer creadoPorId;

    @Column(name = "Fechacreacion")
    @CreatedDate
    private ZonedDateTime fechaCreacion;

    @Column(name = "Actualizadoporid")
    private Integer actualizadoPorId;

    @Column(name = "Fechaactualizacion")
    @LastModifiedDate
    private ZonedDateTime fechaActualizacion;
}
