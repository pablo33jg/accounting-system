package com.pablo

import com.pablo.model.TiposPolizas
import com.pablo.model.UsuariosBean
import com.pablo.service.TiposPolizasService
import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.HttpStatus
import io.micronaut.http.client.RxHttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.runtime.EmbeddedApplication
import io.micronaut.test.extensions.spock.annotation.MicronautTest
import spock.lang.AutoCleanup
import spock.lang.Shared
import spock.lang.Specification
import javax.inject.Inject

@MicronautTest
class TipospolizasSpec extends Specification {

    @Inject @Shared @AutoCleanup @Client("/v1/tipos-polizas")
    RxHttpClient client;

    @Inject
    JwtTokenUtil jwtTokenUtil;

    @Inject
    TiposPolizasService tiposPolizasService;

    @Inject
    EmbeddedApplication<?> application

    UsuariosBean usuariosBean;
    def authToken;

    void 'test it works'() {
        expect:
        application.running
    }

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

    def "get a tipo poliza"(){
        given:
            def tipoPoliza = create("Dr", "Diario")
            tiposPolizasService.save(tipoPoliza)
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
}
