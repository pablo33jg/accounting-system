package com.pablo.polizas.filter;

import com.pablo.polizas.exception.AuthTokenExpireException;
import com.pablo.polizas.service.UsuariosService;
import com.pablo.polizas.util.JwtTokenUtil;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Date;

@Component
@Order(0)
public class RequestFilter implements Filter {

    @Value("${environment}")
    private String environment;

    @Autowired
    UsuariosService usuariosService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Override
    public void doFilter(
            ServletRequest servletRequest,
            ServletResponse servletResponse,
            FilterChain filterChain) throws IOException, ServletException {
        //System.out.println("filtering");

        HttpServletResponse response = (HttpServletResponse)servletResponse;
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, PUT, OPTIONS, DELETE");
        response.setHeader("Access-Control-Allow-Credentials", "true");
        response.setHeader("Access-Control-Max-Age", "3600");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, x-requested-with, authToken");

        response.setHeader("Access-Control-Allow-Headers", "Content-Type, x-requested-with, authToken");

        HttpServletRequest httpRequest = (HttpServletRequest)servletRequest;

        String path = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();
        String authToken = httpRequest.getHeader( "authToken" );
        String context = httpRequest.getContextPath();

        if(environment.equals("prod")) {
            if(httpRequest.getMethod().equals("OPTIONS") || path.startsWith(context + "/actuator")){

            }
            else {
                if (!path.equals(context + "/v1/login") &&
                        !path.equals(context + "/v1/nonce") &&
                        !path.equals(context + "/v1/nonce/")) {
                    try {
                        System.out.println("{Request:" + path + ",Method:" + method + ",Fecha: " + LocalDate.now() + ",Token:" + authToken + "}");
                        if (!isValidJwtToken(authToken, httpRequest)) {
                            System.out.println("El authtoken " + authToken + " Es invalido");
                            //response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
                        }
                    } catch (AuthTokenExpireException e) {
                        //response.sendError(HttpServletResponse.SC_PRECONDITION_FAILED, "El token expir�");
                    } catch (IllegalArgumentException | ExpiredJwtException e){
                        //response.sendError(HttpServletResponse.SC_PRECONDITION_FAILED, "Datos incorrectos");
                    } catch (Exception e){
                        e.printStackTrace();
                    }
                }
            }
        }

        filterChain.doFilter(servletRequest, response);
    }

    public Boolean isValidJwtToken(String requestTokenHeader, HttpServletRequest request){
        if(requestTokenHeader !=null && requestTokenHeader.startsWith("Bearer ")){
            String jwtToken = requestTokenHeader.substring(7);
            //String userName = jwtTokenUtil.getUsernameFromToken(jwtToken);
            if(SecurityContextHolder.getContext().getAuthentication() == null){
                UserDetails userDetails = usuariosService.loadUserByUsername(jwtToken);

                if(jwtTokenUtil.validateToken(jwtToken, userDetails)){
                    UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
                }
            }
            return true;
        }else{
            System.out.println("No existe el jwt");
            return false;
        }
    }
}
