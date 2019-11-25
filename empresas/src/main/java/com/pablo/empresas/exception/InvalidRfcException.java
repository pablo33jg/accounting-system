package com.pablo.empresas.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

import java.util.List;
import java.util.stream.Collectors;

@Builder
@Getter
@Setter
public class InvalidRequestException extends RuntimeException {
    private String message;
    private List<String> errores;

    @Tolerate
    InvalidRequestException() {}

    public static InvalidRequestException from(String message, List<ObjectError> errores){
        List<String> e = errores.stream()
                .map(error -> (FieldError)error)
                .map(error -> error.getField() + "-" + error.getDefaultMessage())
                .collect(Collectors.toList());
        return InvalidRequestException.builder()
                .message(message)
                .errores(e)
                .build();
    }
}
