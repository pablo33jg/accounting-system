package com.pablo.polizas.exception;

import lombok.Getter;

@Getter
public class CredentialIncorrectException extends RuntimeException {

    public CredentialIncorrectException(String message){
        super(message);
    }
}
