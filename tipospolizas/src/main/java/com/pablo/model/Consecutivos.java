package com.pablo.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Consecutivos")
@Builder
@Getter
@Setter
public class Consecutivos {

    @Tolerate public Consecutivos(){}

    @Id
    @Column(name = "Empresaid")
    private Integer empresaId;

    @Column(name = "Consecutivo")
    private Integer consecutivo;
}
