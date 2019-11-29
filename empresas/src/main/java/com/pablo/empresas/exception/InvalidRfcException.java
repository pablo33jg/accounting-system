package com.pablo.empresas.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

@Builder
@Getter
@Setter
public class InvalidRfcException extends RuntimeException {
    private String message;

    @Tolerate
    InvalidRfcException() {}

    public static InvalidRfcException from(String rfc, Integer tipoPersona){
        String tipo = tipoPersona.equals(1) ? "Moral" : "Física";
        String message = String.format("El rfc %s es incorrecto para el tipo de personas %s", rfc, tipo);
        return InvalidRfcException.builder()
                .message(message)
                .build();
    }
}
