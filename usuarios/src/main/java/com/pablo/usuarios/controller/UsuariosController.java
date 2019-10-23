package com.pablo.usuarios.controller;

import com.pablo.usuarios.model.Usuarios;
import com.pablo.usuarios.service.UsuariosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("usuarios")
public class UsuariosController {

    @Autowired
    UsuariosService usuariosService;

    @GetMapping("{id}")
    public Usuarios getId(@PathVariable("id")Integer id){
        return usuariosService.findById(id);
    }

    @GetMapping("by-user-name/{usaerName}")
    public Usuarios getByUserName(@PathVariable("userName")String userName){
        return usuariosService.findByUserName(userName);
    }
}
