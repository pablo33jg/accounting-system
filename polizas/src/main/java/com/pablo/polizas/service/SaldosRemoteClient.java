package com.pablo.polizas.service;

import com.pablo.polizas.model.CuentasBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

//@FeignClient(name = "saldos-service", url = "http://localhost:8765/saldos-service/v1/saldos")
@FeignClient(name = "saldos-service", url = "http://localhost:8083/v1/saldos")
public interface SaldosRemoteClient {

    @GetMapping("{cuenta}")
    public CuentasBean addSaldo(
            @PathVariable("cuenta")String cuenta,
            @RequestParam("empresaId")Integer empresaId,
            @RequestParam("ejercicio")Integer ejercicio,
            @RequestParam("periodo")Integer periodo,
            @RequestParam("importe")Double cargo,
            @RequestParam("esCargo")Double abono,
            @RequestHeader("authToken")String authToken
    );
}
