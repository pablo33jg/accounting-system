package com.pablo.cuentas.exception;

public class BadFormatException extends RuntimeException{

    public BadFormatException(String cuenta){
        super(String.format("La cuenta %s no cumple con los requisitos de tamaño y formato del sistema", cuenta));
    }
}
