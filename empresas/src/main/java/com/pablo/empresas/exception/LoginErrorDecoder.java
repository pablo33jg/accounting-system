package com.pablo.empresas.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class LoginErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public UnauthorizedException decode(String methodKey, Response response){
        if(response.status() >= 400 && response.status() <= 499)
            return new UnauthorizedException();
        return (UnauthorizedException)defaultErrorDecoder.decode(methodKey, response);
    }
}
