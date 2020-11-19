package com.pablo.cuentas.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DescriptionEntityNotFoundException extends RuntimeException {

    private String description;
    private String clase;
    public DescriptionEntityNotFoundException(String mensaje){
        super(mensaje);
    }

    public static DescriptionEntityNotFoundException from(String description, String clase){
        String mensaje = String.format("No se encuentra la cuenta %s", description);
        DescriptionEntityNotFoundException ex = new DescriptionEntityNotFoundException(mensaje);
        ex.setDescription(description);
        ex.setClase(clase);
        return ex;
    }
}
