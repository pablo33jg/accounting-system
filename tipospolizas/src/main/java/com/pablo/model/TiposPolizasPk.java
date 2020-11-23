package com.pablo.model;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.Tolerate;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

@Builder
@Getter
@ToString
@Embeddable
public class TiposPolizasPk implements Serializable {

    @Tolerate public TiposPolizasPk() {}

    @Column(name = "Tipoid")
    private Integer tipoId;

    @Column(name = "Empresaid")
    private Integer empresaId;
}
