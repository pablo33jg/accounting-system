package com.pablo.cuentas.service;

import com.pablo.cuentas.config.UsuariosRemoteConfig;
import com.pablo.cuentas.model.UsuariosBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

//@FeignClient(name = "login-service", configuration = UsuariosRemoteConfig.class)
public interface UsuariosRemoteCliente {

    @RequestMapping(method = RequestMethod.GET, value = "/v1/usuarios/by-authtoken")
    UsuariosBean getByAuthToken(@RequestHeader("authToken")String authToken);
}
