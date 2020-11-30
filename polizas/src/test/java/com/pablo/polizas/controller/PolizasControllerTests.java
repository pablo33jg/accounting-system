package com.pablo.polizas.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.polizas.PolizasApplication;
import com.pablo.polizas.model.*;
import com.pablo.polizas.service.CuentasRemoteCliente;
import com.pablo.polizas.service.PolizasService;
import com.pablo.polizas.service.TiposPolizasRemoteService;
import com.pablo.polizas.service.UtilService;
import com.pablo.polizas.util.JwtTokenUtil;
import com.pablo.polizas.util.Util;
import jdk.jfr.ContentType;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Order;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@ContextConfiguration(classes = PolizasApplication.class)
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureRestDocs(outputDir = "build/snippets")
public class PolizasControllerTests {

    @Autowired
    PolizasService polizasService;

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    UtilService utilService;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @Autowired
    CuentasRemoteCliente cuentasRemoteCliente;

    @Autowired
    TiposPolizasRemoteService tiposPolizasRemoteService;

    private String token;
    private UsuariosBean usuario;

    @Before
    public void init() throws Exception{
        usuario = UsuariosBean.builder()
                .id(10000)
                .userName("admin")
                .empresaId(1)
                .build();
        token = "Bearer " + jwtTokenUtil.generateToken(usuario);
    }

    private TiposPolizasBean createTipo(String tipo, String descripcion) {
        TiposPolizasBean tiposPolizasBean = TiposPolizasBean.builder().tipo(tipo)
                .descripcion(descripcion)
                .empresaId(1)
                .build();
        return tiposPolizasRemoteService.insert(tiposPolizasBean, token);
    }

    private CuentasBean createCuentaPadre(String cuenta, String nombre, Integer naturaleza){
        CuentasBean cuentas = CuentasBean.builder()
                .cuenta(cuenta)
                .empresaId(usuario.getEmpresaId())
                .naturaleza(naturaleza)
                .nombre(nombre)
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        return cuentasRemoteCliente.insert(cuentas, token);
    }

    private CuentasBean createCuentaDetalle(String cuenta, String nombre, String cuentaPadre, Integer naturaleza){
        CuentasBean cuentas = CuentasBean.builder()
                .cuenta(cuenta)
                .empresaId(usuario.getEmpresaId())
                .naturaleza(naturaleza)
                .nombre(nombre)
                .cuentaPadre(cuentaPadre)
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        return cuentasRemoteCliente.insert(cuentas, token);
    }

    @Test
    @Order(1)
    public void shouldSavePoliza() throws Exception{
        LocalDateTime fecha = utilService.now();
        System.out.println(fecha.toString());
        TiposPolizasBean tipo = createTipo("Dr", "Diario");
        CuentasBean cuentaPadreCargo = createCuentaPadre("100000000", "Bancos", Util.NATURALEZA_ACREEDORA);
        CuentasBean cuentaCargo = createCuentaDetalle("100001001", "Bancomer", cuentaPadreCargo.getCuenta(), Util.NATURALEZA_ACREEDORA);
        CuentasBean cuentaPadreAbono = createCuentaPadre("200000000", "Porveedores", Util.NATURALEZA_DEUDORA);
        CuentasBean cuentaAbono = createCuentaDetalle("200001001", "Pablo", cuentaPadreAbono.getCuenta(), Util.NATURALEZA_DEUDORA);
        PolizasDetalles detalle1 = PolizasDetalles.builder()
                .cuenta(cuentaCargo.getCuenta())
                .abono(0d)
                .cargo(100d)
                .build();
        PolizasDetalles detalle2 = PolizasDetalles.builder()
                .cuenta(cuentaAbono.getCuenta())
                .abono(100d)
                .cargo(0d).build();
        List<PolizasDetalles> detalles = Stream.of(detalle1,detalle2).collect(Collectors.toList());
        Polizas polizas = Polizas.builder()
                .concepto("Poliza de prueba")
                .empresaId(usuario.getEmpresaId())
                .ejercicio(fecha.getYear())
                .periodo(fecha.getMonthValue())
                .fecha(fecha)
                .tipoId(tipo.getTipoId())
                .usuarioId(usuario.getId())
                .polizasDetalles(detalles)
                .build();

        String json = mapper.writeValueAsString(polizas);
        MvcResult result = mockMvc.perform(
                post("/v1/polizas")
                .contentType(MediaType.APPLICATION_JSON)
                .header("authToken", token)
                .content(json)
        ).andExpect(status().isCreated())
                .andExpect(jsonPath("numero").isNotEmpty())
                .andReturn();
        json = result.getResponse().getContentAsString();
        polizas = mapper.readValue(json, Polizas.class);
        cuentasRemoteCliente.deleteCuentas(cuentaCargo.getCuenta(), cuentaCargo.getEmpresaId(), token);
        cuentasRemoteCliente.deleteCuentas(cuentaAbono.getCuenta(), cuentaAbono.getEmpresaId(), token);
        cuentasRemoteCliente.deleteCuentas(cuentaPadreCargo.getCuenta(), cuentaPadreCargo.getEmpresaId(), token);
        cuentasRemoteCliente.deleteCuentas(cuentaPadreAbono.getCuenta(), cuentaAbono.getEmpresaId(), token);
        tiposPolizasRemoteService.delete(tipo.getTipoId(), tipo.getEmpresaId(), token);
        polizasService.delete(polizas.getPk());
        //System.out.println(json);
    }

    @Test
    @Order(2)
    public void shouldUpdateAPoliza() throws Exception{
        LocalDateTime fecha = utilService.now();
        System.out.println(fecha.toString());
        TiposPolizasBean tipo = createTipo("Dr", "Diario");
        CuentasBean cuentaPadreCargo = createCuentaPadre("100000000", "Bancos", Util.NATURALEZA_ACREEDORA);
        CuentasBean cuentaCargo = createCuentaDetalle("100001001", "Bancomer", cuentaPadreCargo.getCuenta(), Util.NATURALEZA_ACREEDORA);
        CuentasBean cuentaPadreAbono = createCuentaPadre("200000000", "Porveedores", Util.NATURALEZA_DEUDORA);
        CuentasBean cuentaAbono = createCuentaDetalle("200001001", "Pablo", cuentaPadreAbono.getCuenta(), Util.NATURALEZA_DEUDORA);
        PolizasDetalles detalle1 = PolizasDetalles.builder()
                .cuenta(cuentaCargo.getCuenta())
                .abono(0d)
                .cargo(100d)
                .build();
        PolizasDetalles detalle2 = PolizasDetalles.builder()
                .cuenta(cuentaAbono.getCuenta())
                .abono(100d)
                .cargo(0d).build();
        List<PolizasDetalles> detalles = Stream.of(detalle1,detalle2).collect(Collectors.toList());
        Polizas polizas = Polizas.builder()
                .concepto("Poliza de prueba")
                .empresaId(usuario.getEmpresaId())
                .ejercicio(fecha.getYear())
                .periodo(fecha.getMonthValue())
                .fecha(fecha)
                .tipoId(tipo.getTipoId())
                .usuarioId(usuario.getId())
                .polizasDetalles(detalles)
                .build();

        String json = mapper.writeValueAsString(polizas);
        MvcResult result = mockMvc.perform(
                post("/v1/polizas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("authToken", token)
                        .content(json)
        ).andExpect(status().isCreated())
                .andReturn();
        json = result.getResponse().getContentAsString();
        polizas = mapper.readValue(json, Polizas.class);

        polizas.setConcepto("Poliza modificada");
        polizas.getPolizasDetalles().stream()
                .filter(d -> d.getCuenta().equals(cuentaCargo.getCuenta()))
                .forEach(d -> d.setCargo(500d));
        polizas.getPolizasDetalles().stream()
                .filter(d -> d.getCuenta().equals(cuentaAbono.getCuenta()))
                .forEach(d -> d.setAbono(500d));

        json = mapper.writeValueAsString(polizas);
        mockMvc.perform(
                put("/v1/polizas")
                .contentType(MediaType.APPLICATION_JSON)
                .header("authToken", token)
                .content(json)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("concepto").value(polizas.getConcepto()));

        cuentasRemoteCliente.deleteCuentas(cuentaCargo.getCuenta(), cuentaCargo.getEmpresaId(), token);
        cuentasRemoteCliente.deleteCuentas(cuentaAbono.getCuenta(), cuentaAbono.getEmpresaId(), token);
        cuentasRemoteCliente.deleteCuentas(cuentaPadreCargo.getCuenta(), cuentaPadreCargo.getEmpresaId(), token);
        cuentasRemoteCliente.deleteCuentas(cuentaPadreAbono.getCuenta(), cuentaAbono.getEmpresaId(), token);
        tiposPolizasRemoteService.delete(tipo.getTipoId(), tipo.getEmpresaId(), token);
        polizasService.delete(polizas.getPk());
    }
}
