package com.pablo.login.util;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Tolerate;

@Builder
@Getter
@Setter
public class JwtResponse {

    @Tolerate
    public JwtResponse(){}

    private String token;
    private Long expiration;
    private Integer usuarioId;
}
