package com.pablo.polizas.exception;

import lombok.Getter;
import lombok.Setter;
import org.aspectj.bridge.IMessage;

@Getter
@Setter
public class IdEntityNotFoundException extends RuntimeException {

    private Integer id;
    private String desciption;
    private String clase;
    private String message;
    public IdEntityNotFoundException(String mensaje){
        super(mensaje);
    }

    public static IdEntityNotFoundException from(Integer id, String clase){
        String message = String.format("El registro %d del catalogo %s no se encuentra", id, clase);
        IdEntityNotFoundException ex = new IdEntityNotFoundException(message);
        ex.setId(id);
        ex.setMessage(message);
        ex.setClase(clase);
        return ex;
    }

    public static IdEntityNotFoundException from(String description, String clase){
        String message = String.format("El registro %s del catalogo %s no se encuentra", description, clase);
        IdEntityNotFoundException e = new IdEntityNotFoundException(message);
        e.setDesciption(description);
        e.setClase(clase);
        e.setMessage(message);
        return e;
    }
}
