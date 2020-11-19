package com.pablo.polizas.controller;

import com.pablo.polizas.exception.InvalidRequestException;
import com.pablo.polizas.model.Polizas;
import com.pablo.polizas.model.PolizasPk;
import com.pablo.polizas.model.UsuariosBean;
import com.pablo.polizas.service.PolizasService;
import com.pablo.polizas.util.FiltroWrapper;
import com.pablo.polizas.util.JwtTokenUtil;
import com.pablo.polizas.util.ResponseListWrapper;
import feign.Body;
import jdk.jfr.BooleanFlag;
import lombok.experimental.Delegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("v1/polizas")
public class PolizasController {

    @Autowired
    PolizasService polizasService;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @GetMapping
    public Polizas getByKy(
            @Param("empresaId")Integer empresaId,
            @Param("tipoId")Integer tipoId,
            @Param("numero")Integer numero,
            @Param("ejercicio")Integer ejercicio,
            @Param("periodo")Integer periodo
    ){
        return polizasService.findByPk(PolizasPk.builder()
                .empresaId(empresaId)
                .tipoId(tipoId)
                .numero(numero)
                .ejercicio(ejercicio)
                .periodo(periodo).build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Polizas insert(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Polizas polizas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        UsuariosBean usuario = jwtTokenUtil.getClaim(authToken.substring(7));
        polizas.setUsuarioId(usuario.getId());
        return polizasService.save(polizas, authToken);
    }

    @PostMapping("list")
    public ResponseListWrapper<Polizas> getPolizas(
            @Valid @RequestBody FiltroWrapper filtroWrapper,
            BindingResult result
    ) throws NoSuchFieldException, ClassNotFoundException {
        if(result.hasErrors())
            throw InvalidRequestException.from("Filtros incorrectos", result.getAllErrors());
        return ResponseListWrapper.<Polizas>builder()
                .data(polizasService.find(filtroWrapper))
                .total(polizasService.count(filtroWrapper))
                .build();
    }

    @DeleteMapping
    public void delete(
            @RequestParam("empresaId")Integer empresaId,
            @RequestParam("tipoId")Integer tipoId,
            @RequestParam("numero")Integer numero,
            @RequestParam("ejercicioId")Integer ejercicioId,
            @RequestParam("periodo")Integer periodo
    ){
        polizasService.delete(PolizasPk.builder()
                .empresaId(empresaId)
                .tipoId(tipoId)
                .numero(numero)
                .ejercicio(ejercicioId)
                .periodo(periodo)
                .build()
        );
    }
}
