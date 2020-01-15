package com.pablo.saldos.controller;

import com.pablo.saldos.service.SaldosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class SaldosController {

    @Autowired
    SaldosService saldosService;

    @GetMapping("{cuenta}")
    public void addSaldo(
            @PathVariable("cuenta")String cuenta,
            @RequestParam("empresaId")Integer empresaId,
            @RequestParam("ejercicio")Integer ejercicio,
            @RequestParam("periodo")Integer periodo,
            @RequestParam("importe")Double importe,
            @RequestParam("esCargo")Boolean esCargo,
            @RequestHeader("authToken")String authToken
    ){
        saldosService.update(cuenta, empresaId, ejercicio, periodo, importe, esCargo, authToken);
    }
}
