package com.pablo.login.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.login.exception.CredentialIncorrectException;
import com.pablo.login.model.Nonce;
import com.pablo.login.model.Usuarios;
import com.pablo.login.service.NonceService;
import com.pablo.login.service.UsuariosService;
import com.pablo.login.service.UtilService;
import com.pablo.login.util.Util;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Calendar;
import java.util.HashMap;
import java.util.UUID;

@RestController
@RequestMapping("v1")
public class LoginController {

    private final NonceService nonceService;
    private final UsuariosService usuariosService;
    private final ObjectMapper objectMapper;
    private final UtilService utilService;

    @Value("${seconds-expire}")
    private Integer secons;

    public LoginController(
            NonceService nonceService,
            UsuariosService usuariosService,
            ObjectMapper objectMapper,
            UtilService utilService){
        this.usuariosService = usuariosService;
        this.nonceService = nonceService;
        this.objectMapper = objectMapper;
        this.utilService = utilService;
    }

    @PostMapping("login")
    public HttpEntity login(
            @RequestParam("nonceId") Integer nonceId,
            @RequestParam("servicekey") String serviceKey
    ){
        Nonce nonce = nonceService.findById(nonceId);
        Usuarios usuario = nonce.getUsuarioId();
        String sk = usuario.getUserName() + usuario.getPwd() + nonce.getNonce();
        sk = Util.sha256(sk);
        if(!sk.equals(serviceKey))
            throw new CredentialIncorrectException("Datos de usuario incorrectos");
        String authToken = UUID.randomUUID().toString();
        usuario.setAuthToken(authToken);

        Calendar cal = utilService.getCurrentDateTime();
        cal.add(Calendar.SECOND, secons);
        usuario.setTokenExpires(cal);
        usuariosService.update(usuario);


        HashMap<String, Object> map = new HashMap<>();
        map.put("usuario", usuario);
        map.put("authToken", authToken);
        map.put("expires", secons);

        return ResponseEntity.ok(map);
    }

    @PostMapping("logout")
    public void logout(
            @RequestParam("usuarioId") Integer usuarioId){
        Usuarios usuario = usuariosService.findById(usuarioId);
        nonceService.delete(usuarioId);
        usuario.setAuthToken(null);
        usuario.setTokenExpires(null);
        usuariosService.update(usuario);
    }
}
