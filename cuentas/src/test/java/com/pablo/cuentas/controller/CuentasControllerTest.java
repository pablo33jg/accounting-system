package com.pablo.cuentas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
//import lombok.extern.slf4j.Slf4j;
import com.pablo.cuentas.CuentasApplication;
import com.pablo.cuentas.model.Cuentas;
import com.pablo.cuentas.service.CuentasService;
import com.pablo.cuentas.service.UsuariosRemoteCliente;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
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
    private MockMvc mockMvc;
    private MockRestServiceServer mockRestServiceServer;

    @Autowired
    WebApplicationContext webApplicationContext;

    /*@Autowired
    private RestOperations restOperations;*/

    @Autowired
    UsuariosRemoteCliente usuariosRemoteCliente;

    @Autowired
    private CuentasService cuentasService;

    @Autowired
    ObjectMapper objectMapper;

    @Before
    public void setUp() throws Exception{
        mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
        //mockRestServiceServer = MockRestServiceServer.createServer((RestTemplate)restOperations);
        RestTemplate restTemplate = new RestTemplate();
        mockRestServiceServer = MockRestServiceServer.bindTo(restTemplate).build();
    }

    @Test
    public void insertCuentas() throws Exception{
        expectRestCallSuccess();

        Cuentas cuentas = Cuentas.builder()
                .cuenta("100100100")
                .empresaId(1)
                .naturaleza(1)
                .cuentaPadre("100100000")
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
                .header("authToken", "00000000-0000-0000-0000-000000000000")
        ).andExpect(status().isCreated());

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
