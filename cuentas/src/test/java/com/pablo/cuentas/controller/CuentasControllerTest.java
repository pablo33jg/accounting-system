package com.pablo.cuentas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.extern.slf4j.Slf4j;
import com.pablo.cuentas.CuentasApplication;
import com.pablo.cuentas.model.Cuentas;
import com.pablo.cuentas.model.CuentasPk;
import com.pablo.cuentas.model.UsuariosBean;
import com.pablo.cuentas.service.CuentasService;
import com.pablo.cuentas.service.UsuariosRemoteCliente;
import com.pablo.cuentas.service.UsuariosService;
import com.pablo.cuentas.util.JwtTokenUtil;
import com.pablo.cuentas.util.Util;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.client.ExpectedCount;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.client.RequestMatcher;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.restdocs.payload.FieldDescriptor;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.WebApplicationContext;

import static jdk.nashorn.internal.runtime.PropertyDescriptor.GET;
import static org.junit.Assert.assertTrue;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.*;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.prettyPrint;
import static org.springframework.restdocs.payload.JsonFieldType.*;
import static org.springframework.restdocs.payload.PayloadDocumentation.*;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.*;

@WebAppConfiguration
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = CuentasApplication.class)
@AutoConfigureMockMvc
@SpringBootTest(properties = {
        "feign.hystrix.enabled=true"
})
@AutoConfigureRestDocs(outputDir = "build/snippets")
public class CuentasControllerTest {

    private static ObjectMapper mapper = new ObjectMapper();
    private MockRestServiceServer mockRestServiceServer;

    @Autowired
    WebApplicationContext webApplicationContext;

    /*@Autowired
    private RestOperations restOperations;*/

    //@Autowired
    //UsuariosRemoteCliente usuariosRemoteCliente;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CuentasService cuentasService;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    private UsuariosBean usuario;
    private String token;

    @Before
    public void setUp() throws Exception{
        usuario = UsuariosBean.builder()
                .id(10000)
                .userName("admin")
                .empresaId(1)
                .build();
        token = "Bearer " + jwtTokenUtil.generateToken(usuario);
    }

    @Test
    public void insertCuentas() throws Exception{
        Cuentas cuentaPadre = createCuentaPadre("100400000","Activo");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100100")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100400000")
                .nombre("Cuenta detalle")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                post("/v1/cuentas/")
                .contentType(APPLICATION_JSON)
                .content(json)
                .header("authToken", token)
        ).andExpect(status().isCreated());

        cuentasService.delete(cuentas.getPk());
        cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    public void shouldFailWhenInsertCuentasWithBadFormat() throws Exception{
        Cuentas cuentas = Cuentas.builder()
                .cuenta("10010010000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(Util.CUENTAS_NATURALEZA_DEUDORA)
                .nombre("Cuenta nivel1")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                post("/v1/cuentas/")
                        .contentType(APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
            .andExpect(jsonPath("code").value("409"));
    }

    @Test
    public void shouldFailWhenInsertCuentasWithPadreDetalleDontExist() throws Exception{
        //Cuentas cuentaPadre = createCuentaPadre("100100100","Cuenta detalles padre");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100101")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(Util.CUENTAS_NATURALEZA_DEUDORA)
                .cuentaPadre("100100100")
                .nombre("Cuenta detalle detalle")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                post("/v1/cuentas/")
                        .contentType(APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
                .andExpect(jsonPath("code").value("404"));

        //cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    public void shouldFailWhenInsertCuentasWithPadreIsNotDetalle() throws Exception{
        //Cuentas cuentaPadre = createCuentaPadre("100100100","Cuenta detalles padre");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100101")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(Util.CUENTAS_NATURALEZA_DEUDORA)
                .cuentaPadre("100100100")
                .nombre("Cuenta detalle detalle")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                post("/v1/cuentas/")
                        .contentType(APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
                .andExpect(jsonPath("code").value("404"));

        //cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    public void shouldGetACuenta() throws Exception{
        Cuentas cuentaPadre = createCuentaPadre("100600000", "cuenta padre get");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100100")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100600000")
                .nombre("Cuenta detalle get")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);

        String url = String.format("/v1/cuentas/%s?empresaId=%d", cuentas.getCuenta(), cuentas.getEmpresaId());
        mockMvc.perform(
                get(url)
                        .contentType(APPLICATION_JSON)
                        .header("authToken", token)
        ).andExpect(status().isOk())
        .andExpect(jsonPath("cuenta").value(cuentas.getCuenta()));

        cuentasService.delete(cuentas.getPk());
        cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    public void shouldFailWhenGetACuenta() throws Exception{

        String url = String.format("/v1/cuentas/%s?empresaId=%d", "0000000000", 1);
        mockMvc.perform(
                get(url)
                        .contentType(APPLICATION_JSON)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
                .andExpect(jsonPath("code").value("404"));
    }

    @Test
    public void updateCuentas() throws Exception{
        Cuentas cuentaPadre = createCuentaPadre("100200000","Cuenta padre update");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100500")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100200000")
                .nombre("Cuenta detalle d")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        cuentas = cuentasService.save(cuentas);
        cuentas.setNombre("Cuenta Actualizada");

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                put("/v1/cuentas/")
                        .contentType(APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isOk());

        cuentasService.delete(cuentas.getPk());
        cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    public void shouldFailWhenUpdateDuplicateCuentas() throws Exception{
        Cuentas cuentaPadre = createCuentaPadre("100300000", "padre update duplicate");

        Cuentas cuentas1 = Cuentas.builder()
                .cuenta("100101000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100300000")
                .nombre("Cuenta detalle duplicada")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        cuentas1 = cuentasService.save(cuentas1);

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100010")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100300000")
                .nombre("Cuenta detalle1")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        cuentas = cuentasService.save(cuentas);
        cuentas.setNombre("Cuenta detalle duplicada");

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                put("/v1/cuentas/")
                        .contentType(APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
        .andExpect(jsonPath("code").value("402"));

        cuentasService.delete(cuentas1.getPk());
        cuentasService.delete(cuentas.getPk());
        cuentasService.delete(cuentaPadre.getPk());
    }

    private Cuentas createCuentaPadre(String cuenta, String nombre){
        Cuentas cuentas = Cuentas.builder()
                .cuenta(cuenta)
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .nombre(nombre)
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        return cuentasService.save(cuentas);
    }

    @Test
    public void shouldFaildWhenIsDuplicated() throws Exception{
        Cuentas cuentaPadre = createCuentaPadre("100100000", "Padre duplicated");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100211")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100100000")
                .nombre("Cuenta detalle")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        cuentasService.save(cuentas);

        String json = objectMapper.writeValueAsString(cuentas);

        mockMvc.perform(
                post("/v1/cuentas/")
                        .contentType(APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
        .andExpect(jsonPath("code").value("402"))
        .andExpect(jsonPath("message").isNotEmpty());

        cuentasService.delete(cuentas.getPk());
        cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    public void shouldDelete() throws Exception{
        Cuentas cuentaPadre = createCuentaPadre("100100000", "padre delete");

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100200")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100100000")
                .nombre("Cuenta detalle")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();

        cuentasService.save(cuentas);

        mockMvc.perform(
                delete("/v1/cuentas/" + cuentas.getCuenta() + "?empresaId=" + usuario.getEmpresaId())
                .contentType(APPLICATION_JSON)
                .header("authToken", token)
        ).andExpect(status().isOk());
        cuentasService.delete(cuentaPadre.getPk());
    }

    @Test
    @Order(1)
    public void shoudGetFirstLevel() throws Exception{
        List<Cuentas> cuentasList = createCuentas();

        mockMvc.perform(
                get("/v1/cuentas/first-level?empresaId=" + usuario.getEmpresaId())
                .contentType(APPLICATION_JSON)
                .header("authToken", token)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());

        cuentasList.stream()
                .filter(c -> c.getEsDetalle())
                .forEach(c -> cuentasService.delete(c.getPk()));
        cuentasList.stream()
                .filter(c -> !c.getEsDetalle() && !c.getEsInicial())
                .forEach(c -> cuentasService.delete(c.getPk()));
        cuentasList.stream()
                .filter(c -> c.getEsInicial())
                .forEach(c -> cuentasService.delete(c.getPk()));
    }

    @Test
    @Order(2)
    public void shouldGetScondLevel() throws Exception{
        List<Cuentas> cuentasList = createCuentas();

        MvcResult result = mockMvc.perform(
                get("/v1/cuentas/next-level/100000000?empresaId=" + usuario.getEmpresaId())
                        .contentType(APPLICATION_JSON)
                        .header("authToken", token)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andReturn();

        String json = result.getResponse().getContentAsString();
        Cuentas[] animalesArray = objectMapper.readValue(json, Cuentas[].class);

        cuentasList.stream()
                .filter(c -> c.getEsDetalle())
                .forEach(c -> cuentasService.delete(c.getPk()));
        cuentasList.stream()
                .filter(c -> !c.getEsDetalle() && !c.getEsInicial())
                .forEach(c -> cuentasService.delete(c.getPk()));
        cuentasList.stream()
                .filter(c -> c.getEsInicial())
                .forEach(c -> cuentasService.delete(c.getPk()));
    }

    private List<Cuentas> createCuentas(){
        List<Cuentas> cuentasList = new ArrayList<>();
        Cuentas cuentas = Cuentas.builder()
                .cuenta("100000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("")
                .nombre("Cuenta inicial 1")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);

        cuentas = Cuentas.builder()
                .cuenta("100001000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100000000")
                .nombre("Cuenta segundo nivel 1")
                .esDetalle(false)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);

        cuentas = Cuentas.builder()
                .cuenta("100001001")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100001000")
                .nombre("Cuenta detlle 1")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);

        cuentas = Cuentas.builder()
                .cuenta("100001002")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100001000")
                .nombre("Cuenta detlle 2")
                .esDetalle(true)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);

        cuentas = Cuentas.builder()
                .cuenta("100002000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("100000000")
                .nombre("Cuenta nivel 2")
                .esDetalle(false)
                .esInicial(false)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);

        cuentas = Cuentas.builder()
                .cuenta("200000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("")
                .nombre("Cuenta inicial 2")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);

        cuentas = Cuentas.builder()
                .cuenta("300000000")
                .empresaId(usuario.getEmpresaId())
                .naturaleza(1)
                .cuentaPadre("")
                .nombre("Cuenta inicial 3")
                .esDetalle(false)
                .esInicial(true)
                .esDeResultados(false)
                .build();
        cuentasService.save(cuentas);
        cuentasList.add(cuentas);
        return cuentasList;
    }

    private void expectRestCallSuccess() {
        mockRestServiceServer.expect(ExpectedCount.manyTimes(),
                requestContainsUri("/v1/usuarios/by-authtoken"))
                .andExpect(method(org.springframework.http.HttpMethod.GET))
                .andRespond(withSuccess("{\"id\": 1,\n" +
                        "        \"nombre\": \"Administrador\",\n" +
                        "        \"userName\": \"admin\",\n" +
                        "        \"correoElectronico\": \"kw_z@hotmail.com\",\n" +
                        "        \"rolId\": 1,\n" +
                        "        \"tipo\": 5}", APPLICATION_JSON));
    }

    public RequestMatcher requestContainsUri(String uri) {
        return new RequestContainsUriMatcher(uri);
    }

    public class RequestContainsUriMatcher implements RequestMatcher {
        private final String uri;

        public RequestContainsUriMatcher(String uri) {
            this.uri = uri;
        }

        @Override
        public void match(ClientHttpRequest request) throws IOException, AssertionError {

        }
    }
}
