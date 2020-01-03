package com.pablo.saldos.service;

import com.pablo.saldos.model.UsuariosBean;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

//@FeignClient(name = "login-service", configuration = UsuariosRemoteConfig.class)
public interface UsuariosRemoteCliente {

    @RequestMapping(method = RequestMethod.GET, value = "/v1/usuarios/by-authtoken")
    UsuariosBean getByAuthToken(@RequestHeader("authToken") String authToken);
}
