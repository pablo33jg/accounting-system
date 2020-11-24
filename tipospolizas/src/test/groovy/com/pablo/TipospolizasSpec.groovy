package com.pablo

import com.pablo.model.ErrorBean
import com.pablo.model.TiposPolizas
import com.pablo.model.TiposPolizasPk
import com.pablo.model.UsuariosBean
import com.pablo.service.TiposPolizasService
import io.micronaut.context.ApplicationContext
import io.micronaut.core.annotation.Order
import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import io.micronaut.http.client.RxHttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.http.client.exceptions.HttpClientResponseException
import io.micronaut.runtime.server.EmbeddedServer
import io.micronaut.test.extensions.spock.annotation.MicronautTest
import jdk.net.SocketFlow
import spock.lang.AutoCleanup
import spock.lang.Shared
import spock.lang.Specification
import javax.inject.Inject

@MicronautTest(transactional = false)
class TipospolizasSpec extends Specification {

    @Inject @Shared @AutoCleanup @Client("/v1/tipos-polizas")
    RxHttpClient client;

    @Inject
    JwtTokenUtil jwtTokenUtil;

    @Inject
    TiposPolizasService tiposPolizasService

    @Shared @Inject
    EmbeddedServer embeddedServer

    @Shared
    @AutoCleanup
    static ApplicationContext context;

    static {
        context = ApplicationContext.run()
    }

    UsuariosBean usuariosBean;
    def authToken;

    def setup(){
        usuariosBean = UsuariosBean.builder().id(10000).userName("admin").empresaId(1).build()
        authToken = "Bearer " + jwtTokenUtil.generateToken(usuariosBean)
    }

    def create(String tipo, String descripcion){
        return TiposPolizas.builder()
            .empresaId(usuariosBean.getEmpresaId())
            .tipo(tipo)
            .descripcion(descripcion)
            .build()
    }

    @Order(1)
    def "get a tipo poliza"(){
        given:
            def tipoPoliza = create("Dr", "Diario")
            tipoPoliza = tiposPolizasService.save(tipoPoliza)
            def ruta = String.format("/%d?empresaId=%d", tipoPoliza.getTipoId(), tipoPoliza.getEmpresaId())
            def request = HttpRequest.GET(ruta).header("authToken", authToken)
        when:
            HttpResponse response = client.toBlocking().exchange(request, TiposPolizas.class)
        then:
            response.status == HttpStatus.OK
            response.body != null
            response.body.get().getDescripcion().equals(tipoPoliza.getDescripcion())
        tiposPolizasService.delete(tipoPoliza.tiposPolizasPk)
    }

    @Order(6)
    def "fail when get a tipo poliza"(){
        given:
        def ruta = String.format("/%d?empresaId=%d", 0, 1)
        def request = HttpRequest.GET(ruta).header("authToken", authToken)
        HttpResponse response
        when:
        try {
            response = client.toBlocking().exchange(request)
        }catch(HttpClientResponseException e){
            response = e.getResponse()
        }
        then:
        response.status == HttpStatus.BAD_REQUEST
        response.body != null
        response.getBody(ErrorBean.class).get().getCode().equals("404")
    }

    @Order(2)
    def "get list of tipos by empresa"(){
        given:
            def tipoPoliza1 = create("Dr", "Diario")
            tipoPoliza1 = tiposPolizasService.save(tipoPoliza1)
            def tipoPoliza2 = create("Ig", "Ingreso")
            tipoPoliza2 = tiposPolizasService.save(tipoPoliza2)
            def ruta = String.format("/by-empresa?empresaId=%d", tipoPoliza2.getEmpresaId())
            def request = HttpRequest.GET(ruta).header("authToken", authToken)
        when:
            HttpResponse response = client.toBlocking().exchange(request, List<TiposPolizas>.class)
        then:
            response.status == HttpStatus.OK
            response.body != null
            response.body.get().size() >= 0
        tiposPolizasService.delete(tipoPoliza1.getTiposPolizasPk())
        tiposPolizasService.delete(tipoPoliza2.getTiposPolizasPk())
    }

    @Order(3)
    def "save a tipo poliza"(){
        given:
            def tipoPoliza = create("Dr", "Diario")
            def ruta = String.format("/")
            def request = HttpRequest.POST(ruta, tipoPoliza).header("authToken", authToken)
        when:
            HttpResponse response = client.toBlocking().exchange(request, TiposPolizas.class)
        then:
            response.status == HttpStatus.CREATED
            response.body != null
            response.body.get().getTipo() == tipoPoliza.getTipo()
        def tipo = response.body.get();
        tiposPolizasService.delete(TiposPolizasPk.builder().tipoId(tipo.getTipoId()).empresaId(tipo.getEmpresaId()).build())
    }

    @Order(4)
    def "fail when is duplicate"(){
        given:
            def tipoPoliza1 = create("Dr", "Diario")
            tipoPoliza1 = tiposPolizasService.save(tipoPoliza1)
            def tipoPoliza2 = create("Dr", "Ingreso")
            def ruta = String.format("/")
            def request = HttpRequest.POST(ruta, tipoPoliza2).header("authToken", authToken)
            HttpResponse response
        when:
            try{
                response = client.toBlocking().exchange(request)
            }catch(HttpClientResponseException e){
                response = e.getResponse()
            }
        then:
            response.status == HttpStatus.BAD_REQUEST
            response.body != null
            response.getBody(ErrorBean.class).get().getCode().equals("406")
        tiposPolizasService.delete(TiposPolizasPk.builder().tipoId(tipoPoliza1.getTipoId()).empresaId(tipoPoliza1.getEmpresaId()).build())
    }

    @Order(8)
    def "fail when save with bad and missing information"(){
        given:
        def tipoPoliza1 = create(null, "Di")
        def ruta = String.format("/")
        def request = HttpRequest.POST(ruta, tipoPoliza1).header("authToken", authToken)
        HttpResponse response
        when:
        try{
            response = client.toBlocking().exchange(request)
        }catch(HttpClientResponseException e){
            response = e.getResponse()
        }
        then:
        response.status == HttpStatus.BAD_REQUEST
        response.body != null
        response.getBody(ErrorBean.class).get().getCode().equals("400")
    }

    @Order(5)
    def "fail when update a duplicate"(){
        given:
        def tipoPoliza1 = create("Dr", "Diario")
        tipoPoliza1 = tiposPolizasService.save(tipoPoliza1)
        def tipoPoliza2 = create("Ig", "Ingreso")
        tipoPoliza2 = tiposPolizasService.save(tipoPoliza2)
        tipoPoliza2.setTipo("Dr")
        def ruta = String.format("/")
        def request = HttpRequest.PUT(ruta, tipoPoliza2).header("authToken", authToken)
        HttpResponse response
        when:
        try{
            response = client.toBlocking().exchange(request)
        }catch(HttpClientResponseException e){
            response = e.getResponse()
        }
        then:
        response.status == HttpStatus.BAD_REQUEST
        response.body != null
        response.getBody(ErrorBean.class).get().getCode().equals("406")
        tiposPolizasService.delete(TiposPolizasPk.builder().tipoId(tipoPoliza1.getTipoId()).empresaId(tipoPoliza1.getEmpresaId()).build())
        tiposPolizasService.delete(TiposPolizasPk.builder().tipoId(tipoPoliza2.getTipoId()).empresaId(tipoPoliza2.getEmpresaId()).build())
    }

    @Order(7)
    def "update tipo poliza"(){
        def tipoPoliza1 = create("Dr", "Diario")
        tipoPoliza1 = tiposPolizasService.save(tipoPoliza1)
        tipoPoliza1.setDescripcion("Descripcion actualizada")
        def ruta = String.format("/")
        def request = HttpRequest.PUT(ruta, tipoPoliza1).header("authToken", authToken)
        when:
            HttpResponse response = client.toBlocking().exchange(request, TiposPolizas.class)
        then:
        response.status == HttpStatus.OK
        response.body != null
        response.body.get().getDescripcion().equals(tipoPoliza1.getDescripcion())
        tiposPolizasService.delete(TiposPolizasPk.builder().tipoId(tipoPoliza1.getTipoId()).empresaId(tipoPoliza1.getEmpresaId()).build())
    }

    @Order(9)
    def "delete"(){
        def tipo = create("Dr", "Diario")
        tipo = tiposPolizasService.save(tipo)
        def ruta = String.format("/%d?empresaId=%d", tipo.getTipoId(), tipo.getEmpresaId())
        def request = HttpRequest.DELETE(ruta).header("authToken", authToken)
        when:
            HttpResponse response = client.toBlocking().exchange(request)
        then:
            response.status == HttpStatus.OK
    }

    @Order(10)
    def "fail when delete a missing"(){
        def ruta = String.format("/%d?empresaId=%d", 0, 1)
        def request = HttpRequest.DELETE(ruta).header("authToken", authToken)
        HttpResponse response
        when:
            try {
                response = client.toBlocking().exchange(request)
            }catch(HttpClientResponseException e){
                response = e.getResponse()
            }
        then:
        response.status == HttpStatus.OK
    }
}
