package com.pablo.cuentas.controller;

import com.pablo.cuentas.exception.InvalidRequestException;
import com.pablo.cuentas.model.Cuentas;
import com.pablo.cuentas.model.CuentasPk;
import com.pablo.cuentas.model.UsuariosBean;
import com.pablo.cuentas.service.CuentasService;
import com.pablo.cuentas.service.UsuariosRemoteCliente;
import com.pablo.cuentas.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("v1/cuentas")
public class CuentasController {

    @Autowired
    CuentasService cuentasService;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cuentas insert(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Cuentas cuentas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        UsuariosBean usuariosBean = jwtTokenUtil.getClaim(authToken.substring(7));
        cuentas.setCreadoPorId(usuariosBean.getId());
        cuentas.setActualizadoPorId(usuariosBean.getId());
        return cuentasService.save(cuentas);
    }

    @GetMapping("{cuenta}")
    public Cuentas getByCuenta(
            @PathVariable("cuenta")String cuenta,
            @RequestParam("empresaId")Integer empresaId){
        return cuentasService.findById(CuentasPk.builder().cuenta(cuenta).empresaId(empresaId).build());
    }

    @PutMapping
    public Cuentas update(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Cuentas cuentas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        UsuariosBean usuariosBean = jwtTokenUtil.getClaim(authToken.substring(7));
        cuentas.setActualizadoPorId(usuariosBean.getId());
        return cuentasService.update(cuentas);
    }

    @DeleteMapping("{cuenta}")
    public void delete(@PathVariable("cuenta")String cuenta,
                       @RequestParam("empresaId")Integer empresaId){
        cuentasService.delete(CuentasPk.builder().cuenta(cuenta).empresaId(empresaId).build());
    }

    @GetMapping("first-level")
    public List<Cuentas> getByNivel(
            @RequestParam("empresaId") Integer empresaId
    ){
        return cuentasService.findFirstLevel(empresaId);
    }

    @GetMapping("next-level/{cuenta}")
    public List<Cuentas> getNextLevel(
            @PathVariable("cuenta") String cuenta,
            @RequestParam("empresaId") Integer empresaId
    ){
        return cuentasService.findNextLevel(CuentasPk.builder().cuenta(cuenta).empresaId(empresaId).build());
    }

    @GetMapping("{cuenta}/completer")
    public List<Cuentas> getBYCuenta(@PathVariable("cuenta")String cuenta, @RequestParam("empresaId")Integer empresaId){
        return cuentasService.findByCuenta(cuenta, empresaId);
    }
}
