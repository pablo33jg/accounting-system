package com.pablo.cuentas.config;

import com.pablo.cuentas.exception.LoginErrorDecoder;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;

@Configuration
@EnableFeignClients(basePackages = {"com.pablo.cuentas.service"})
public class UsuariosRemoteConfig {

    @Bean
    public BasicAuthenticationInterceptor basicAuthenticationInterceptor(
            @Value("${usuarios.username:admin}") String username,
            @Value("${usuarios.password:secreto}")String password
    ){
        return new BasicAuthenticationInterceptor(username, password);
    }

    @Bean
    public LoginErrorDecoder loginErrorDecoder(){
        return new LoginErrorDecoder();
    }
}
