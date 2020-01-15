package com.pablo.saldos.service;

import com.pablo.saldos.model.UsuariosBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "login-service", configuration = LoginRemoteCliente.class)
public interface LoginRemoteCliente {

    @RequestMapping(method = RequestMethod.GET, value = "/v1/login")
    UsuariosBean getByAuthToken(@RequestParam("pwd") String password,
                                @RequestBody UsuariosBean usuariosBean);
}
