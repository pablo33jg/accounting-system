package com.pablo.saldos.controllerTests;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.saldos.model.CuentasBean;
import com.pablo.saldos.model.UsuariosBean;
import com.pablo.saldos.service.CuentasRemoteCliente;
import com.pablo.saldos.service.LoginRemoteCliente;
import com.pablo.saldos.service.SaldosService;
import com.pablo.saldos.util.Filtro;
import com.pablo.saldos.util.FiltroWrapper;
import com.pablo.saldos.util.JwtTokenUtil;
import com.pablo.saldos.SaldosApplication;
import com.pablo.saldos.model.Saldos;
import org.junit.After;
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
import org.springframework.util.MultiValueMap;

import javax.validation.Valid;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@ContextConfiguration(classes = SaldosApplication.class)
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureRestDocs(outputDir = "build/snippets")
public class SaldosControllerTests {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    SaldosService saldosService;

    @Autowired
    CuentasRemoteCliente cuentasRemoteCliente;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @Autowired
    MockMvc mockMvc;

    private UsuariosBean usuario;
    private String authToken;
    private List<CuentasBean> cuentasList;

    @Before
    public void init() throws Exception{
        usuario = UsuariosBean.builder()
                .id(10000)
                .userName("admin")
                .empresaId(1)
                .build();
        authToken = "Bearer " + jwtTokenUtil.generateToken(usuario);
        cuentasList = new ArrayList<>();
        CuentasBean cuentas = CuentasBean.builder()
                .cuenta("100000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .nombre("Cuenta inicial 1")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        cuentasRemoteCliente.createCuenta(cuentas, authToken);
        cuentasList.add(cuentas);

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
        cuentasRemoteCliente.createCuenta(cuentas, authToken);
        cuentasList.add(cuentas);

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
        cuentasRemoteCliente.createCuenta(cuentas, authToken);
        cuentasList.add(cuentas);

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
        cuentasRemoteCliente.createCuenta(cuentas, authToken);
        cuentasList.add(cuentas);
    }

    @After
    public void terminate() throws Exception{
        cuentasList.stream()
                .filter(c -> c.getEsDetalle())
                .forEach(c -> cuentasRemoteCliente.deleteCuentas(c.getCuenta(), c.getEmpresaId(), authToken));

        cuentasList = cuentasList.stream()
                .filter(c -> !c.getEsDetalle())
                .collect(Collectors.toList());

        cuentasList.stream()
                .filter(c -> c.getCuentaPadre() != null && !c.getCuentaPadre().equals(""))
                .forEach(c -> cuentasRemoteCliente.deleteCuentas(c.getCuenta(), c.getEmpresaId(), authToken));

        cuentasList = cuentasList.stream()
                .filter(c -> c.getCuentaPadre() == null || c.getCuentaPadre().equals(""))
                .collect(Collectors.toList());

        cuentasList.stream()
                .forEach(c -> cuentasRemoteCliente.deleteCuentas(c.getCuenta(), c.getEmpresaId(), authToken));
    }

    /*@Test
    public void shouldGetCuenta() throws Exception{
        CuentasBean cuentaPadre = cuentasRemoteCliente.createCuenta(CuentasBean.builder()
                .cuenta("900000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("")
                .nombre("Cuenta padre saldo")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build(), authToken);

        CuentasBean cuentas = cuentasRemoteCliente.createCuenta(CuentasBean.builder()
                .cuenta("900100000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre(cuentaPadre.getCuenta())
                .nombre("Cuenta detalle saldo")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build(), authToken);


        mockMvc.perform(
                get("/v1/saldos/900000000/cuenta?empresaId=" + usuario.getEmpresaId())
                        .contentType(APPLICATION_JSON)
                        .header("authToken", authToken)
        ).andExpect(status().isOk())
        .andExpect(jsonPath("cuenta").value(cuentas.getCuenta()));
        cuentasRemoteCliente.deleteCuentas(cuentas.getCuenta(), cuentas.getEmpresaId(), authToken);
        cuentasRemoteCliente.deleteCuentas(cuentaPadre.getCuenta(), cuentaPadre.getEmpresaId(), authToken);
    }*/

    @Test
    @Order(1)
    public void shouldAddCargo()throws Exception{
        String cuenta = "100001001";
        Integer ejercicio = Calendar.getInstance().get(Calendar.YEAR);
        Integer periodo = Calendar.getInstance().get(Calendar.MONTH) + 1;
        mockMvc.perform(
                get("/v1/saldos/100001001")
                .header("authToken", authToken)
                .contentType(APPLICATION_JSON)
                .param("empresaId", usuario.getEmpresaId().toString())
                .param("ejercicio", String.valueOf(ejercicio))
                .param("periodo", String.valueOf(periodo))
                .param("cargo", String.valueOf(200))
                .param("abono", String.valueOf(0))
        ).andExpect(status().isOk());

        Saldos saldos = saldosService.findByEjercicioPeriodo("100001001", usuario.getEmpresaId(), ejercicio, periodo);
        assertEquals(saldos.getCargo(), Double.valueOf(200));
        assertEquals(saldos.getAbono(), Double.valueOf(0));
        saldos = saldosService.findByEjercicioPeriodo("100000000", usuario.getEmpresaId(), ejercicio, periodo);
        assertEquals(saldos.getCargo(), Double.valueOf(200));
        assertEquals(saldos.getAbono(), Double.valueOf(0));

        cuentasList.stream().forEach(s -> {
            try{
                saldosService.delete(s.getCuenta(), usuario.getEmpresaId(), ejercicio, periodo);
            }catch(Exception e){

            }
        });
    }

    @Test
    @Order(2)
    public void shouldAddAbono()throws Exception{
        String cuenta = "100001001";
        Integer ejercicio = Calendar.getInstance().get(Calendar.YEAR);
        Integer periodo = Calendar.getInstance().get(Calendar.MONTH) + 1;
        mockMvc.perform(
                get("/v1/saldos/100001001")
                        .header("authToken", authToken)
                        .contentType(APPLICATION_JSON)
                        .param("empresaId", usuario.getEmpresaId().toString())
                        .param("ejercicio", String.valueOf(ejercicio))
                        .param("periodo", String.valueOf(periodo))
                        .param("abono", String.valueOf(200))
                        .param("cargo", String.valueOf(0))
        ).andExpect(status().isOk());

        Saldos saldos = saldosService.findByEjercicioPeriodo("100001001", usuario.getEmpresaId(), ejercicio, periodo);
        assertEquals(saldos.getAbono(), Double.valueOf(200));
        assertEquals(saldos.getCargo(), Double.valueOf(0));
        saldos = saldosService.findByEjercicioPeriodo("100000000", usuario.getEmpresaId(), ejercicio, periodo);
        assertEquals(saldos.getAbono(), Double.valueOf(200));
        assertEquals(saldos.getCargo(), Double.valueOf(0));

        cuentasList.stream().forEach(s -> {
            try{
                saldosService.delete(s.getCuenta(), usuario.getEmpresaId(), ejercicio, periodo);
            }catch(Exception e){

            }
        });
    }

    /*@Test
    public void shouldFailWhenMissingCuenta() throws Exception{
        LocalDate fecha = LocalDate.now();
        String cuenta = "100001003";
        Integer ejercicio = fecha.getYear();
        Integer periodo = fecha.getMonthValue();
        mockMvc.perform(
                get("/v1/saldos/" + cuenta)
                        .header("authToken", authToken)
                        .contentType(APPLICATION_JSON)
                        .param("empresaId", usuario.getEmpresaId().toString())
                        .param("ejercicio", String.valueOf(ejercicio))
                        .param("periodo", String.valueOf(periodo))
                        .param("importe", String.valueOf(200))
                        .param("esCargo", String.valueOf(false))
        ).andExpect(status().isBadRequest())
        .andExpect(jsonPath("code").value("404"));
    }*/
}
