package com.pablo.saldos.service;

import com.pablo.saldos.config.LoginRemoteConfig;
import com.pablo.saldos.model.UsuariosBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "login-service", configuration = LoginRemoteConfig.class, url = "http://localhost:8765/login-service/")
public interface LoginRemoteCliente {

    @GetMapping("v1/usuarios/{id}")
    UsuariosBean getUsuarioById(
            @PathVariable("id")Integer id,
            @RequestHeader("authToken")String authToken
    );

    @PostMapping("v1/login")
    String login(
            @RequestParam("pwd")String pwd,
            @RequestBody UsuariosBean usuariosBean
    );
}
