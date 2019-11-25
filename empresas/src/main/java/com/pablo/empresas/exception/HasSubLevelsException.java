package com.pablo.cuentas.exception;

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
public class HasSubLevelsException extends RuntimeException {
    private String message;

    @Tolerate
    HasSubLevelsException() {}

    public static HasSubLevelsException from(String message){
        return HasSubLevelsException.builder()
                .message(message)
                .build();
    }
}
