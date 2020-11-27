package com.pablo.saldos.service;

import com.pablo.saldos.model.CuentasBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "cuentas-service")
//@FeignClient(name = "cuentas-service", configuration = CuentasRemoteConfig.class, url = "http://localhost:8082/v1/cuentas")
//@FeignClient(name = "cuentas-service", configuration = CuentasRemoteConfig.class, url = "http://localhost:8765/cuentas-service/v1/cuentas")
public interface CuentasRemoteCliente {

    @RequestMapping(method = RequestMethod.GET, value = "/v1/cuentas/{cuenta}")
    CuentasBean getByCuenta(
            @PathVariable("cuenta")String cuenta,
            @RequestParam("empresaId")Integer empresaId,
            @RequestHeader("authToken") String authToken);

    @PostMapping
    CuentasBean createCuenta(@RequestBody CuentasBean cuentasBean,
                             @RequestHeader("authToken")String authToken);

    @DeleteMapping("/v1/cuentas/{cuenta}")
    void deleteCuentas(@PathVariable("cuenta") String cuenta,
                       @RequestParam("empresaId")Integer empresaId,
                       @RequestHeader("authToken")String authToken);

    @GetMapping("/v1/cuentas/{cuenta}")
    CuentasBean findByCuentaId(
            @PathVariable("cuenta")String cuenta,
            @RequestParam("empresaId")Integer empresaId,
            @RequestHeader("authToken")String authToken
    );
}