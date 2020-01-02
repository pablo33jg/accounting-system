package com.pablo.empresas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.empresas.EmpresasApplication;
import com.pablo.empresas.model.Empresas;
import com.pablo.empresas.model.UsuariosBean;
import com.pablo.empresas.repository.UtilDao;
import com.pablo.empresas.service.EmpresasService;
import com.pablo.empresas.service.UtilService;
import com.pablo.empresas.util.Filtro;
import com.pablo.empresas.util.FiltroWrapper;
import com.pablo.empresas.util.JwtTokenUtil;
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

import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@ContextConfiguration(classes = EmpresasApplication.class)
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureRestDocs(outputDir = "build/snippets")
public class EmpresasControllerTests {

    @Autowired
    EmpresasService empresasService;

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    UtilService utilService;

    @Autowired
    JwtTokenUtil jwtTokenUtil;

    @Autowired
    UtilDao utilDao;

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

    @Test
    public void shouldSaveAnEmpresa() throws Exception{
        Empresas empresa = Empresas.builder()
                .nombre("Empresa guardada sa de cv")
                .partnerId(0)
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();

        String json = objectMapper.writeValueAsString(empresa);

        MvcResult result = mockMvc.perform(
                post("/v1/empresas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json)
                .header("authToken", token)
        ).andExpect(status().isCreated())
                .andExpect(jsonPath("id").isNumber())
                .andReturn();

        json = result.getResponse().getContentAsString();

        Empresas entity = objectMapper.readValue(json, Empresas.class);
        empresasService.delete(entity.getId());
    }

    @Test
    public void shouldUpdateAnEmpresa() throws Exception{
        Empresas empresa = Empresas.builder()
                .nombre("Empresa a actualizar sa de cv")
                .partnerId(0)
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa = empresasService.save(empresa);
        String nombre = "Empresa editada sa de cv";
        empresa.setNombre(nombre);

        String json = objectMapper.writeValueAsString(empresa);

        MvcResult result = mockMvc.perform(
                put("/v1/empresas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("id").isNumber())
                .andExpect(jsonPath("nombre").value(nombre))
                .andReturn();

        json = result.getResponse().getContentAsString();

        Empresas entity = objectMapper.readValue(json, Empresas.class);
        empresasService.delete(entity.getId());
    }

    @Test
    public void shouldGetAnEmpresa() throws Exception{
        Empresas empresa = Empresas.builder()
                .nombre("Empresa obtenida sa de cv")
                .partnerId(0)
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa = empresasService.save(empresa);

        String json = objectMapper.writeValueAsString(empresa);

        MvcResult result = mockMvc.perform(
                get("/v1/empresas/" + empresa.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("authToken", token)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("id").isNumber())
                .andExpect(jsonPath("nombre").value(empresa.getNombre()))
                .andReturn();

        json = result.getResponse().getContentAsString();

        Empresas entity = objectMapper.readValue(json, Empresas.class);
        empresasService.delete(entity.getId());
    }

    @Test
    public void shouldFailWhenGetAMissingEmpresa() throws Exception{
        MvcResult result = mockMvc.perform(
                get("/v1/empresas/0")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("authToken", token)
        ).andExpect(status().isNotFound())
                .andExpect(jsonPath("message").isNotEmpty())
                .andReturn();
    }

    @Test
    public void shouldGetEmpresasList() throws Exception{
        Empresas empresa1 = Empresas.builder()
                .nombre("Empresa prueba sa de cv")
                .partnerId(0)
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa1 = empresasService.save(empresa1);
        Empresas empresa2 = Empresas.builder()
                .nombre("Empresa prueba2 sa de cv")
                .partnerId(0)
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa2 = empresasService.save(empresa2);

        ArrayList<Filtro> filtros = new ArrayList<>();
        filtros.add(Filtro.builder()
                .name("nombre")
                .type("contains")
                .filter("prueba2")
                .filterType("text")
                .build());
        filtros.add(Filtro.builder()
                .name("tipoPersona")
                .type("equals")
                .filter("2")
                .filterType("number")
                .build());
        /*String calendar = Util.getUsDate(utilDao.getCurrentDate().getTime());
        filtros.add(Filtro.builder()
                .name("fechaCreacion")
                .type("equals")
                .dateFrom(calendar)
                .filterType("date")
                .build());*/
        FiltroWrapper wrapper = FiltroWrapper.builder()
                .page(1)
                .size(10)
                .filtros(new ArrayList<Filtro>(filtros))
                .build();

        String json = objectMapper.writeValueAsString(wrapper);

        MvcResult result = mockMvc.perform(
                post("/v1/empresas/list")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("total").value(1))
                .andExpect(jsonPath("data").isArray())
                .andReturn();
        empresasService.delete(empresa1.getId());
        empresasService.delete(empresa2.getId());
    }

    @Test
    public void shouldFailWhenGetEmpresasList() throws Exception{
        ArrayList<Filtro> filtros = new ArrayList<>();
        filtros.add(Filtro.builder()
                .name("nombre")
                .type("contains")
                .filter("prueba2")
                .filterType("text")
                .build());
        FiltroWrapper wrapper = FiltroWrapper.builder()
                .page(1)
                .filtros(new ArrayList<Filtro>(filtros))
                .build();

        String json = objectMapper.writeValueAsString(wrapper);

        MvcResult result = mockMvc.perform(
                post("/v1/empresas/list")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
                .andExpect(jsonPath("message").isNotEmpty())
                .andReturn();
    }

    @Test
    public void shouldFailWhenSaveAnEmpresaWithMissingInformation() throws Exception{
        Empresas empresa = Empresas.builder()
                .nombre("Empresa error sa de cv")
                .rfc("XAXX010101000")
                .build();

        String json = objectMapper.writeValueAsString(empresa);

        MvcResult result = mockMvc.perform(
                post("/v1/empresas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
                .andReturn();
    }

    @Test
    public void shouldGetPartnersList() throws Exception{
        Empresas empresa1 = Empresas.builder()
                .nombre("Empresa padre sa de cv")
                .partnerId(0)
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa1 = empresasService.save(empresa1);
        Empresas empresa2 = Empresas.builder()
                .nombre("Empresa partner sa de cv")
                .partnerId(empresa1.getId())
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa2 = empresasService.save(empresa2);

        Empresas empresa3 = Empresas.builder()
                .nombre("Empresa partner2 sa de cv")
                .partnerId(empresa1.getId())
                .tipoPersona(2)
                .rfc("XAXX010101000")
                .build();
        empresa3 = empresasService.save(empresa3);

        MvcResult result = mockMvc.perform(
                get("/v1/empresas/" + empresa1.getId() + "/partners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("authToken", token)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andReturn();
        empresasService.delete(empresa2.getId());
        empresasService.delete(empresa3.getId());
        empresasService.delete(empresa1.getId());
    }

    @Test
    public void souldFailWhenInsertAnFiscalCompanyWithGenericRfc() throws Exception{
        Empresas empresa1 = Empresas.builder()
                .nombre("Empresa rfc generico sa de cv")
                .partnerId(0)
                .tipoPersona(1)
                .rfc("XAXX010101000")
                .build();
        String json = objectMapper.writeValueAsString(empresa1);

        MvcResult result = mockMvc.perform(
                post("/v1/empresas/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isBadRequest())
                .andExpect(jsonPath("message").isNotEmpty())
                .andReturn();
    }

    @Test
    public void souldFailWhenInsertADuplicatedEmpresa() throws Exception{
        Empresas empresa1 = Empresas.builder()
                .nombre("Empresa rfc fiscal sa de cv")
                .partnerId(0)
                .tipoPersona(1)
                .rfc("JUP851118000")
                .build();
        empresa1 = empresasService.save(empresa1);

        Empresas empresa2 = Empresas.builder()
                .nombre("Otra empresa rfc fiscal sa de cv")
                .partnerId(0)
                .tipoPersona(1)
                .rfc("JUP851118000")
                .build();
        String json = objectMapper.writeValueAsString(empresa2);

        MvcResult result = mockMvc.perform(
                post("/v1/empresas/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .header("authToken", token)
        ).andExpect(status().isConflict())
                .andExpect(jsonPath("message").isNotEmpty())
                .andReturn();

        empresasService.delete(empresa1.getId());
    }
}
