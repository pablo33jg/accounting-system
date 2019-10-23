package com.pablo.login.controller;

import com.pablo.login.model.Nonce;
import com.pablo.login.model.Usuarios;
import com.pablo.login.service.NonceService;
import com.pablo.login.service.UsuariosService;
import com.pablo.login.util.Util;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/nonce")
public class NonceController {

    private final UsuariosService usuariosService;
    private final NonceService nonceService;

    public NonceController(
            UsuariosService usuariosService,
            NonceService nonceService){
        this.usuariosService = usuariosService;
        this.nonceService = nonceService;
    }

    @PostMapping
    public Nonce getNonce(@RequestParam("userName") String userName){
        System.out.println("Entro a nonce");
        Usuarios usuario = usuariosService.findByUserName(userName);
        Nonce nonce = Nonce.builder()
                .usuarioId(usuario)
                .nonce(Util.randomString(13))
                .build();
        nonceService.save(nonce);
        return nonce;
    }
}
