package com.pablo.polizas.service;

import com.pablo.polizas.model.TiposPolizasBean;
import feign.Body;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "tipos-polizas-service", url = "http://localhost:8765/tipos-polizas-service/v1/tipos-polizas")
public interface TiposPolizasRemoteService {

    @GetMapping("{tipoId}")
    TiposPolizasBean getById(@PathVariable("tipoId")Integer tipoId, @RequestParam("empresaId")Integer empresaId);

    @DeleteMapping("{tipoId}")
    void delete(@PathVariable("tipoId")Integer tipoId, @RequestParam("empresaId")Integer empresaId);

    @PostMapping
    TiposPolizasBean insert(@RequestBody TiposPolizasBean tiposPolizasBean, @RequestHeader("authToken")String authToken);
}
