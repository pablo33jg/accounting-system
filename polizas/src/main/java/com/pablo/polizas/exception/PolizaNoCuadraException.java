package com.pablo.polizas.exception;

public class PolizaNoCuadraException extends RuntimeException {

    public PolizaNoCuadraException(Double cargos, Double abonos){
        super(String.format("La suma de cargos (%d) y abonos (%d) no son iguales", cargos, abonos));
    }
}
