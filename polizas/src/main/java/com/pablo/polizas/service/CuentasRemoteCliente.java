package com.pablo.polizas.service;

import com.pablo.polizas.config.CuentasRemoteConfig;
import com.pablo.polizas.model.CuentasBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "cuentas-service", configuration = CuentasRemoteConfig.class, url = "http://localhost:8082/")
public interface CuentasRemoteCliente {

    @RequestMapping(method = RequestMethod.GET, value = "/v1/cuentas/{cuenta}")
    CuentasBean getByCuenta(
            @PathVariable("cuenta") String cuenta,
            @RequestParam("empresaId") Integer empresaId,
            @RequestHeader("authToken") String authToken);

    @PostMapping(value = "/v1/cuentas")
    CuentasBean createCuenta(@RequestBody CuentasBean cuentasBean,
                             @RequestHeader("authToken") String authToken);

    @DeleteMapping("/v1/cuentas/{cuenta}")
    void deleteCuentas(@PathVariable("cuenta") String cuenta,
                       @RequestParam("empresaId") Integer empresaId,
                       @RequestHeader("authToken") String authToken);

    @GetMapping("/v1/cuentas/{cuenta}")
    CuentasBean findByCuentaId(
            @PathVariable("cuenta") String cuenta,
            @RequestParam("empresaId") Integer empresaId,
            @RequestHeader("authToken") String authToken
    );
}