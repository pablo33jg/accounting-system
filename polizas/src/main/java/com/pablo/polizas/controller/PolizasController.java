package com.pablo.polizas.controller;

import com.pablo.polizas.exception.InvalidRequestException;
import com.pablo.polizas.exception.PolizaNoCuadraException;
import com.pablo.polizas.model.*;
import com.pablo.polizas.service.CuentasRemoteCliente;
import com.pablo.polizas.service.PolizasService;
import com.pablo.polizas.service.TiposPolizasRemoteService;
import com.pablo.polizas.util.FiltroWrapper;
import com.pablo.polizas.util.JwtTokenUtil;
import com.pablo.polizas.util.ResponseListWrapper;
import feign.Body;
import jdk.jfr.BooleanFlag;
import lombok.experimental.Delegate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("v1/polizas")
public class PolizasController {

    @Autowired
    PolizasService polizasService;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @Autowired
    TiposPolizasRemoteService tiposPolizasRemoteService;

    @Autowired
    private CuentasRemoteCliente cuentasRemoteCliente;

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
        validateTipoPoliza(polizas.getTipoId(), polizas.getEmpresaId());
        UsuariosBean usuario = jwtTokenUtil.getClaim(authToken.substring(7));
        polizas.setUsuarioId(usuario.getId());
        polizas.setUsuarioModificacionId(usuario.getId());
        polizas.getPolizasDetalles().forEach(d -> {
            BeanUtils.copyProperties(polizas, d);
            CuentasBean cuentasBean = cuentasRemoteCliente.findByCuentaId(d.getCuenta(), d.getEmpresaId(), authToken);
        });
        Optional<Double> sumaCargos = polizas.getPolizasDetalles().stream().map(d -> d.getCargo()).reduce(Double::sum);
        Optional<Double> sumaAbonos = polizas.getPolizasDetalles().stream().map(d -> d.getAbono()).reduce(Double::sum);
        if(sumaAbonos.isPresent() && sumaCargos.isPresent()){
            if(!sumaAbonos.get().equals(sumaCargos.get()))
                throw new PolizaNoCuadraException(sumaCargos.get(), sumaAbonos.get());
        } else
            throw new PolizaNoCuadraException(sumaCargos.isPresent() ? sumaCargos.get() : 0d, sumaAbonos.isPresent() ? sumaAbonos.get() : 0d);
        return polizasService.save(polizas, authToken);
    }

    private void validateTipoPoliza(Integer tipoId, Integer empresaId){
        TiposPolizasBean tiposPolizasBean = tiposPolizasRemoteService.getById(tipoId, empresaId);
    }

    @PutMapping
    public Polizas update(
            @RequestHeader("authToken")String authToken,
            @Valid @RequestBody Polizas polizas,
            BindingResult result
    ){
        if(result.hasErrors())
            throw InvalidRequestException.from("Datos incorrectos", result.getAllErrors());
        validateTipoPoliza(polizas.getTipoId(), polizas.getEmpresaId());
        UsuariosBean usuariosBean = jwtTokenUtil.getClaim(authToken.substring(7));
        polizas.setUsuarioModificacionId(usuariosBean.getId());
        return polizasService.update(polizas, authToken);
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
