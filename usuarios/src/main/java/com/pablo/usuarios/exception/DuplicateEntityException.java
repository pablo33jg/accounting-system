package com.pablo.usuarios.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DuplicateEntityException extends RuntimeException {

    private String duplicate;
    private String clase;
    public DuplicateEntityException(String mensaje){
        super(mensaje);
    }

    public static DuplicateEntityException from(String duplicate, String clase){
        String mensaje = String.format("El registro en %s con %s ya existe",clase, duplicate);
        DuplicateEntityException ex = new DuplicateEntityException(mensaje);
        ex.setDuplicate(duplicate);
        ex.setClase(clase);
        return ex;
    }
}
