package com.pablo.login.controller;

import com.pablo.login.exception.InvalidRequestException;
import com.pablo.login.model.Usuarios;
import com.pablo.login.service.UsuariosService;
import com.pablo.login.util.FiltroWrapper;
import com.pablo.login.util.ResponseListWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("v1/usuarios")
public class UsuariosController {

    @Autowired
    UsuariosService usuariosService;

    @GetMapping("{id}")
    public Usuarios getById(@PathVariable("id")Integer id){
        return usuariosService.findById(id);
    }

    @PostMapping("list")
    public ResponseListWrapper<Usuarios> getByList(@RequestBody FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException {
        return ResponseListWrapper.<Usuarios>builder()
                .data(usuariosService.findPageData(filtros))
                .total(usuariosService.countAll(filtros))
                .build();
    }

    @PostMapping
    public Usuarios insert(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Usuarios usuarios,
            BindingResult results
    ){
        if(results.hasErrors())
            throw InvalidRequestException.from("Datos de usuario incorrectos", results.getAllErrors());
        Usuarios entity = usuariosService.findByAuthToken(authToken);
        usuarios.setCreadoPorId(entity.getId());
        usuarios.setActualizadoPorId(entity.getId());
        return usuariosService.save(usuarios);
    }

    @PutMapping
    public Usuarios update(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Usuarios usuarios,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos de usuario incorrectos", result.getAllErrors());
        Usuarios entity = usuariosService.findByAuthToken(authToken);
        usuarios.setActualizadoPorId(entity.getId());
        return usuariosService.update(usuarios);
    }

    @GetMapping("by-authtoken")
    public Usuarios getByAuthToken(@RequestHeader("authToken")String authToken){
        return usuariosService.findByAuthToken(authToken);
    }
}
