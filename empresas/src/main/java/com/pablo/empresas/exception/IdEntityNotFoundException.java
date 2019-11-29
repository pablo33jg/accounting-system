package com.pablo.empresas.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IdEntityNotFoundException extends RuntimeException {

    private Integer id;
    private String clase;
    public IdEntityNotFoundException(String mensaje){
        super(mensaje);
    }

    public static IdEntityNotFoundException from(Integer id, String clase){
        String mensaje = String.format("El %s con duplicated %d no se encuentra",clase, id);
        IdEntityNotFoundException ex = new IdEntityNotFoundException(mensaje);
        ex.setId(id);
        ex.setClase(clase);
        return ex;
    }
}
