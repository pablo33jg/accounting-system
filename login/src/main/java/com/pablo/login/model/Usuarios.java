package com.pablo.login.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jdk.nashorn.internal.parser.Token;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Calendar;
import java.util.Objects;

@Entity
@Table(name = "Usuarios")
@Builder
@Getter
@Setter
public class Usuarios {

    @Tolerate
    public Usuarios(){}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;

    @Column(name = "Nombrecompleto")
    @NotNull
    @Size(min = 4, max = 200)
    private String nombre;

    @Column(name = "Empresaid")
    @NotNull
    private Integer empresaId;

    @Column(name = "Username")
    @NotNull
    @Size(min = 4, max = 10)
    private String userName;

    @Column(name = "Pwd")
    @NotNull
    @JsonIgnore
    private String pwd;

    @Column(name = "Authtoken")
    @JsonIgnore
    private String authToken;

    @Column(name = "Correoelectronico")
    private String correoElectronico;

    @Column(name = "Rolid")
    @NotNull
    private Integer rolId;

    @Column(name = "Tokenexpires")
    @JsonIgnore
    private Calendar tokenExpires;

    @Column(name = "Tipo", insertable = false, updatable = false)
    private Integer tipo;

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
        Usuarios usuarios = (Usuarios) o;
        return Objects.equals(id, usuarios.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
