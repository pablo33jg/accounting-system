package com.pablo.controller;

import com.pablo.exception.DuplicateEntityException;
import com.pablo.exception.EntityNotFoundException;
import com.pablo.model.ErrorBean;
import com.pablo.model.TiposPolizas;
import com.pablo.model.TiposPolizasPk;
import com.pablo.service.TiposPolizasService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.*;
import io.micronaut.http.annotation.Error;

import javax.inject.Inject;
import javax.validation.ConstraintViolationException;
import javax.validation.Valid;
import java.util.List;

@Controller("/v1/tipos-polizas")
public class TiposPolizasController {

    @Inject
    private TiposPolizasService tiposPolizasService;

    @Get("/{tipoId}")
    public TiposPolizas getById(@PathVariable("tipoId")Integer tipoId, @QueryValue("empresaId")Integer empresaId){
        return tiposPolizasService.findById(TiposPolizasPk.builder().tipoId(tipoId).empresaId(empresaId).build());
    }

    @Get("/by-empresa")
    public List<TiposPolizas> getByEmpresaId(@QueryValue("empresaId")Integer empresaId){
        return tiposPolizasService.findByEmpresaId(empresaId);
    }

    @Post
    @Status(HttpStatus.CREATED)
    public TiposPolizas insert(@Valid @Body TiposPolizas tiposPolizas){
        return tiposPolizasService.save(tiposPolizas);
    }

    @Put
    public TiposPolizas update(@Valid @Body TiposPolizas tiposPolizas){
        return tiposPolizasService.update(tiposPolizas);
    }

    @Delete("/{tipoId}")
    public void delete(@PathVariable("tipoId")Integer tipoId, @QueryValue("empresaId")Integer empresaId){
        tiposPolizasService.delete(TiposPolizasPk.builder().tipoId(tipoId).empresaId(empresaId).build());
    }

    @Error(exception = ConstraintViolationException.class)
    public HttpResponse<ErrorBean> badOrMissingInformation(ConstraintViolationException e){
        return HttpResponse.badRequest().body(
                ErrorBean.builder().code("400").message(e.getMessage()).build()
        );
    }

    @Error(exception = DuplicateEntityException.class)
    public HttpResponse<ErrorBean> doplicated(DuplicateEntityException e){
        return  HttpResponse.badRequest().body(
                ErrorBean.builder().code("406").message(e.getMessage()).build()
        );
    }

    @Error(exception = EntityNotFoundException.class)
    public HttpResponse<ErrorBean> notFound(EntityNotFoundException e){
        return HttpResponse.badRequest().body(
                ErrorBean.builder().code("404").message(e.getMessage()).build()
        );
    }
}
