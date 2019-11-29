package com.pablo.empresas.exception;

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
        String mensaje = String.format("El registro con descripcion %d no se encuentra", description);
        DescriptionEntityNotFoundException ex = new DescriptionEntityNotFoundException(mensaje);
        ex.setDescription(description);
        ex.setClase(clase);
        return ex;
    }
}
