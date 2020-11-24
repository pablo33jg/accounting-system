package com.pablo.filter;

import com.pablo.JwtTokenUtil;
import com.pablo.model.ErrorBean;
import com.pablo.service.UsuariosService;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.micronaut.core.async.publisher.Publishers;
import io.micronaut.http.*;
import io.micronaut.http.annotation.Filter;
import io.micronaut.http.filter.HttpServerFilter;
import io.micronaut.http.filter.ServerFilterChain;
import io.micronaut.security.authentication.UserDetails;
import org.reactivestreams.Publisher;

import javax.inject.Inject;
import java.util.Optional;

@Filter(value = "/**")
public class RequestFilter implements HttpServerFilter {

    @Inject
    private JwtTokenUtil jwtTokenUtil;

    @Inject
    private UsuariosService usuariosService;

    @Override
    public Publisher<MutableHttpResponse<?>> doFilter(HttpRequest<?> request, ServerFilterChain chain) {System.out.println("------------------2222filter2222--------------");
        try{
            if(request.getPath().startsWith("/v1/tipos-polizas")){
                System.out.println("------------------filter--------------");
                String token = request.getHeaders().get("authToken");
                System.out.println(String.format("{path: %s, method: %s, token: %s}", request.getPath(), request.getMethod(), token));
                isValidJwtToken(token);
            }
        }catch (MalformedJwtException e){
            return Publishers.just(HttpResponse.status(HttpStatus.UNAUTHORIZED).body(ErrorBean.builder().code("408").message("JWT expired").build()));
        }catch(JwtException e){
            return Publishers.just(HttpResponse.status(HttpStatus.UNAUTHORIZED).body(ErrorBean.builder().code("408").message("JWT expired").build()));
        }
        return chain.proceed(request);
    }

    public void isValidJwtToken(String requestTokenHeader){
        if(requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer "))
            throw new MalformedJwtException("El token no existe");
        String jwtToken = requestTokenHeader.substring(7);
        try {
            UserDetails userDetails = usuariosService.loadUserByUsername(jwtToken);
            if (!jwtTokenUtil.validateToken(jwtToken, userDetails)) {
                throw new JwtException("El token no es valido");
            }
        }catch(Exception e){
            e.printStackTrace();
            throw new MalformedJwtException(e.getMessage());
        }
    }

    protected void handleResponse(HttpRequest<?> request, MutableHttpResponse<?> response) {
        HttpHeaders headers = request.getHeaders();
        Optional<String> originHeader = headers.getOrigin();
    }

    protected Optional<MutableHttpResponse<?>> handleRequest(HttpRequest request) {
        return Optional.empty();
    }
}
