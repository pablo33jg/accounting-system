package com.pablo.exception;

public class DuplicateEntityException extends RuntimeException {

    public DuplicateEntityException(String tipo){
        super(String.format("El tipo de poliza %s ya existe", tipo));
    }
}
