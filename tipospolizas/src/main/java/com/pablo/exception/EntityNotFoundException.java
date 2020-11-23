package com.pablo.exception;

import com.pablo.model.TiposPolizasPk;

public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(TiposPolizasPk pk){
        super(String.format("El tipo de poliza con id %d de la empresa %d no existe", pk.getTipoId(), pk.getEmpresaId()));
    }
}
