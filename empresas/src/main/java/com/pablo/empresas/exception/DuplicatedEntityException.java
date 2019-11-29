package com.pablo.empresas.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DuplicatedEntityException extends RuntimeException {

    private String duplicated;
    private String clase;
    public DuplicatedEntityException(String mensaje){
        super(mensaje);
    }

    public static DuplicatedEntityException from(String duplicated, String clase){
        String mensaje = String.format("Registro duplicado %s", duplicated);
        DuplicatedEntityException ex = new DuplicatedEntityException(mensaje);
        ex.setDuplicated(duplicated);
        ex.setClase(clase);
        return ex;
    }
}
