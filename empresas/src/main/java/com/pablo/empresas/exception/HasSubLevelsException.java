package com.pablo.empresas.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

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
