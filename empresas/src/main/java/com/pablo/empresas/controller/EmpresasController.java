package com.pablo.empresas.controller;

import com.pablo.empresas.exception.InvalidRequestException;
import com.pablo.empresas.exception.InvalidRfcException;
import com.pablo.empresas.model.Empresas;
import com.pablo.empresas.model.UsuariosBean;
import com.pablo.empresas.service.EmpresasService;
import com.pablo.empresas.util.FiltroWrapper;
import com.pablo.empresas.util.JwtTokenUtil;
import com.pablo.empresas.util.ResponseListWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("v1/empresas")
public class EmpresasController {

    @Autowired
    EmpresasService empresasService;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @GetMapping("{id}")
    private Empresas getById(@PathVariable("id")Integer id){
        return empresasService.findById(id);
    }

    @PostMapping("list")
    public ResponseListWrapper<Empresas> getPage(
            @Valid @RequestBody FiltroWrapper filtroWrapper,
            BindingResult result
            ) throws NoSuchFieldException, ClassNotFoundException {
        if(result.hasErrors())
            throw InvalidRequestException.from("Filtros incorrectos", result.getAllErrors());
        return ResponseListWrapper.<Empresas>builder()
                .data(empresasService.findPage(filtroWrapper))
                .total(empresasService.count(filtroWrapper))
                .build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Empresas insert(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Empresas empresas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        validateRfc(empresas.getRfc(), empresas.getTipoPersona());
        UsuariosBean usuariosBean = jwtTokenUtil.getClaim(authToken.substring(7));
        empresas.setCreadoPorId(usuariosBean.getId());
        empresas.setActualizadoPorId(usuariosBean.getId());
        return empresasService.save(empresas);
    }

    @PutMapping
    public Empresas update(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Empresas empresas,
            BindingResult result
    ){
        if(result.hasErrors())
            InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        validateRfc(empresas.getRfc(), empresas.getTipoPersona());
        UsuariosBean usuariosBean = jwtTokenUtil.getClaim(authToken.substring(7));
        empresas.setActualizadoPorId(usuariosBean.getId());
        return empresasService.update(empresas);
    }

    private void validateRfc(String rfc, Integer tipoPersona){
        if(tipoPersona.equals(1) && rfc.length() != 12)
            throw InvalidRfcException.from(rfc, tipoPersona);
        if(tipoPersona.equals(2) && rfc.length() != 13)
            throw InvalidRfcException.from(rfc, tipoPersona);
    }

    @GetMapping("{id}/partners")
    public List<Empresas> getPartners(
            @PathVariable("id")Integer id
    ){
        return empresasService.findPartners(id);
    }
}
