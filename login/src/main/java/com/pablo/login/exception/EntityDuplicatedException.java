package com.pablo.login.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntityDuplicatedException extends RuntimeException {

    private String duplicated;
    private String clase;
    public EntityDuplicatedException(String mensaje){
        super(mensaje);
    }

    public static EntityDuplicatedException from(String duplicated, String clase){
        String mensaje = String.format("Registro duplicado %s", duplicated);
        EntityDuplicatedException ex = new EntityDuplicatedException(mensaje);
        ex.setDuplicated(duplicated);
        ex.setClase(clase);
        return ex;
    }
}
