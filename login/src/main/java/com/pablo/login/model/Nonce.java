package com.pablo.login.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.*;

@Entity
@Table(name = "Nonce")
@Getter
@Setter
@Builder
public class Nonce {

    @Tolerate
    public Nonce(){}

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "Nonce")
    public String nonce;

    @ManyToOne(targetEntity = Usuarios.class)
    @JoinColumn(name = "Usuarioid")
    public Usuarios usuarioId;
}
