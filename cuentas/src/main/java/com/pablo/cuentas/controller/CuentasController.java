package com.pablo.cuentas.controller;

import com.pablo.cuentas.exception.InvalidRequestException;
import com.pablo.cuentas.model.Cuentas;
import com.pablo.cuentas.model.UsuariosBean;
import com.pablo.cuentas.service.CuentasService;
import com.pablo.cuentas.service.UsuariosRemoteCliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("v1/cuentas")
public class CuentasController {

    @Autowired
    UsuariosRemoteCliente usuariosRemoteCliente;

    @Autowired
    CuentasService cuentasService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cuentas insert(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Cuentas cuentas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        UsuariosBean usuariosBean = usuariosRemoteCliente.getByAuthToken(authToken);
        cuentas.setCreadoPorId(usuariosBean.getId());
        cuentas.setActualizadoPorId(usuariosBean.getId());
        return cuentasService.save(cuentas);
    }

    @GetMapping("{cuenta}")
    public Cuentas getByCuenta(@PathVariable("cuenta")String cuenta){
        return cuentasService.findById(cuenta);
    }

    @PutMapping
    public Cuentas update(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Cuentas cuentas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        
    }
}
