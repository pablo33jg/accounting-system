package com.pablo.login.model;

import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Tolerate;

@Builder
@Getter
public class JwtExpiration {

    @Tolerate public JwtExpiration(){}

    private Long expiration;
}
