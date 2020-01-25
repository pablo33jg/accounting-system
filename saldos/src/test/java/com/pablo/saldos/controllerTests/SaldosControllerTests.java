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

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
    LoginRemoteCliente loginRemoteCliente;

    @Autowired
    MockMvc mockMvc;

    private UsuariosBean usuario;
    private String authToken;
    private final String pwd = "8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918";
    private List<CuentasBean> cuentasList;

    @Before
    public void init() throws Exception{
        usuario = UsuariosBean.builder().userName("admin").empresaId(1).build();
        authToken = "Bearer " + loginRemoteCliente.login(pwd, usuario);
        cuentasList = new ArrayList<>();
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
        cuentasList.stream().forEach(c -> cuentasRemoteCliente.deleteCuentas(c.getCuenta(), c.getEmpresaId(), authToken));
    }

    @Test
    public void shouldGetCuenta() throws Exception{
        CuentasBean cuentas = CuentasBean.builder()
                .cuenta("900000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("")
                .nombre("Cuenta get 1")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        cuentasRemoteCliente.createCuenta(cuentas, authToken);

        mockMvc.perform(
                get("/v1/saldos/900000000/cuenta?empresaId=" + usuario.getEmpresaId())
                        .contentType(APPLICATION_JSON)
                        .header("authToken", authToken)
        ).andExpect(status().isOk())
        .andExpect(jsonPath("cuenta").value(cuentas.getCuenta()));
        cuentasRemoteCliente.deleteCuentas(cuentas.getCuenta(), cuentas.getEmpresaId(), authToken);
    }

    /*@Test
    public void shouldAddSAldos()throws Exception{

    }*/
}
