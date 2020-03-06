package com.pablo.polizas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.polizas.PolizasApplication;
import com.pablo.polizas.model.CuentasBean;
import com.pablo.polizas.model.Polizas;
import com.pablo.polizas.model.PolizasDetalles;
import com.pablo.polizas.model.UsuariosBean;
import com.pablo.polizas.service.CuentasRemoteCliente;
import com.pablo.polizas.service.PolizasService;
import com.pablo.polizas.service.UtilService;
import com.pablo.polizas.util.JwtTokenUtil;
import com.pablo.polizas.util.Util;
import jdk.jfr.ContentType;
import org.junit.Before;
import org.junit.Test;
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

        CuentasBean cuentas = CuentasBean.builder()
                .cuenta("100000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("")
                .nombre("Cuenta inicial 1")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        cuentasRemoteCliente.createCuenta(cuentas, token);

        cuentas = CuentasBean.builder()
                .cuenta("100001000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100000000")
                .nombre("Cuenta segundo nivel 1")
                .esDetalle(false)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasRemoteCliente.createCuenta(cuentas, token);

        cuentas = CuentasBean.builder()
                .cuenta("100001001")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100001000")
                .nombre("Cuenta detlle 1")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasRemoteCliente.createCuenta(cuentas, token);

        cuentas = CuentasBean.builder()
                .cuenta("100001002")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100001000")
                .nombre("Cuenta detlle 2")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasRemoteCliente.createCuenta(cuentas, token);
    }

    @Test
    public void shouldSavePoliza() throws Exception{
        LocalDateTime fecha = utilService.now();
        System.out.println(fecha.toString());
        PolizasDetalles detalle1 = PolizasDetalles.builder()
                .cuenta("100001001")
                .abono(0d)
                .cargo(100d)
                .build();
        PolizasDetalles detalle2 = PolizasDetalles.builder()
                .cuenta("100001002")
                .abono(100d)
                .cargo(0d).build();
        List<PolizasDetalles> detalles = Stream.of(detalle1,detalle2).collect(Collectors.toList());
        Polizas polizas = Polizas.builder()
                .concepto("Poliza de prueba")
                .empresaId(usuario.getEmpresaId())
                .ejercicio(fecha.getYear())
                .periodo(fecha.getMonthValue())
                .fecha(fecha)
                .tipoId(1)
                .usuarioId(usuario.getId())
                .polizasDetalles(detalles)
                .build();

        String json = mapper.writeValueAsString(polizas);
        MvcResult result = mockMvc.perform(
                post("/polizas")
                .contentType(MediaType.APPLICATION_JSON)
                .header("authToken", token)
                .content(json)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("id").isNotEmpty())
                .andReturn();
        json = result.getResponse().getContentAsString();
        polizas = mapper.readValue(json, Polizas.class);
        polizasService.delete(polizas.getPk());
        System.out.println(json);
    }
}
