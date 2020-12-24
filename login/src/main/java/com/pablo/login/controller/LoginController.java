package com.pablo.login.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.login.exception.CredentialIncorrectException;
import com.pablo.login.model.JwtExpiration;
import com.pablo.login.model.Nonce;
import com.pablo.login.model.Usuarios;
import com.pablo.login.service.NonceService;
import com.pablo.login.service.UsuariosService;
import com.pablo.login.service.UtilService;
import com.pablo.login.util.JwtResponse;
import com.pablo.login.util.JwtTokenUtil;
import com.pablo.login.util.Util;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;

@RestController
@RequestMapping("v1/login")
//@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

    private final NonceService nonceService;
    private final UsuariosService usuariosService;
    private final ObjectMapper objectMapper;
    private final UtilService utilService;
    private final JwtTokenUtil jwtTokenUtil;
    private final AuthenticationManager authenticationManager;

    @Value("${seconds-expire}")
    private Integer secons;

    public LoginController(
            NonceService nonceService,
            UsuariosService usuariosService,
            ObjectMapper objectMapper,
            UtilService utilService,
            JwtTokenUtil jwtTokenUtil,
            AuthenticationManager authenticationManager){
        this.usuariosService = usuariosService;
        this.nonceService = nonceService;
        this.objectMapper = objectMapper;
        this.utilService = utilService;
        this.jwtTokenUtil = jwtTokenUtil;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("loginaaa")
    public HttpEntity logina(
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

    @PostMapping
    public JwtResponse login(
            @RequestBody Usuarios usuarios,
            @RequestParam("pwd") String password
    ){
        authenticate(usuarios.getUserName(), password);
        final Usuarios userDetails = usuariosService.findByUserName(usuarios.getUserName());
        final String token = jwtTokenUtil.generateToken(userDetails);
        Date fecha = jwtTokenUtil.getExpirationDateFromToken(token);
        return JwtResponse.builder().token(token).expiration(fecha.getTime()).usuarioId(userDetails.getId()).build();
        //return JwtResponse.builder().token(token).build();
    }

    private void authenticate(String userName, String password){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, password));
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

    @GetMapping("expires")
    public JwtExpiration getExpiration(
            @RequestHeader("authToken")String authToken
    ){
        authToken = authToken.substring(7);
        Date fecha = jwtTokenUtil.getExpirationDateFromToken(authToken);
        return JwtExpiration.builder().expiration(fecha.getTime()).build();
    }

    @PutMapping
    public JwtResponse update(
            @RequestHeader("authToken") String authToken
    ){
        authToken = authToken.substring(7);
        if(jwtTokenUtil.isTokenExpired(authToken))
            throw new ExpiredJwtException(null, jwtTokenUtil.getAllClaimsFromToken(authToken), "Tocken expirado");
        String userName = jwtTokenUtil.getUsernameFromToken(authToken);
        final Usuarios userDetails = usuariosService.findByUserName(userName);
        final String token = jwtTokenUtil.generateToken(userDetails);
        Date fecha = jwtTokenUtil.getExpirationDateFromToken(token);
        return JwtResponse.builder().token(token).expiration(fecha.getTime()).usuarioId(userDetails.getId()).build();
    }
}
