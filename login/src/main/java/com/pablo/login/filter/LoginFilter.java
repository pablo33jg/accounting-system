package com.pablo.login.filter;

import com.pablo.login.exception.AuthTokenExpireException;
import com.pablo.login.exception.DescriptionEntityNotFoundException;
import com.pablo.login.model.Usuarios;
import com.pablo.login.service.UsuariosService;
import com.pablo.login.util.JwtTokenUtil;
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
import java.util.Date;

@Component
@Order(0)
public class LoginFilter implements Filter {

    @Value("${environment}")
    private String environment;

    @Autowired
    private UsuariosService usuariosService;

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

       // response.setHeader("Access-Control-Allow-Headers", "Content-Type, x-requested-with, authToken");


        HttpServletRequest httpRequest = (HttpServletRequest)servletRequest;

        final String requestTokenHeader = httpRequest.getHeader("authToken");

        String path = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();
        String authToken = httpRequest.getHeader( "authToken" );
        String context = httpRequest.getContextPath();

        if(environment.equals("prod")) {
            if(httpRequest.getMethod().equals("OPTIONS") || path.startsWith(context + "/actuator")){

            }
            else {
                System.out.println("{Request:" + path + ",Method:" + method + ",Token:" + authToken + ",Fecha: " + new Date() + "}");
                if (!path.equals(context + "/v1/login") &&
                        !path.equals(context + "/v1/login/expires") &&
                        !path.equals(context + "/v1/nonce") &&
                        !path.equals(context + "/v1/nonce/") &&
                        !path.equals(context + "/error")) {
                    try {
                        if (!isValidJwtToken(authToken, httpRequest)) {
                            System.out.println("El authtoken " + authToken + " Es invalido");
                            //response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
                            //return;
                        }
                    } catch (AuthTokenExpireException e) {
                        //response.sendError(HttpServletResponse.SC_PRECONDITION_FAILED, "El token expir�");
                        //return;
                    } catch (IllegalArgumentException | ExpiredJwtException e){
                        //response.sendError(HttpServletResponse.SC_PRECONDITION_FAILED, "Datos incorrectos");
                        //return;
                    }
                }
            }
        }

        filterChain.doFilter(servletRequest, response);
    }

    public Boolean isValidJwtToken(String requestTokenHeader, HttpServletRequest request){
        if(requestTokenHeader !=null && requestTokenHeader.startsWith("Bearer ")){
            String jwtToken = requestTokenHeader.substring(7);
            String userName = jwtTokenUtil.getUsernameFromToken(jwtToken);
            if(SecurityContextHolder.getContext().getAuthentication() == null){
                UserDetails userDetails = usuariosService.loadUserByUsername(userName);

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

    public Boolean isAuthTokenValid(String authToken, String environment ) throws AuthTokenExpireException{
        Usuarios usuario;
        try{
            usuario = usuariosService.findByAuthToken(authToken);
        }catch(DescriptionEntityNotFoundException e){
            return false;
        }
        if( usuario != null ){
            Date now = new Date();
            Date aa = usuario.getTokenExpires() == null ? null : usuario.getTokenExpires().getTime();
            if(environment.equals("prod")) {
                if(aa == null)
                    throw new AuthTokenExpireException("El token no existe");
                if(now.compareTo(aa) > 0)
                    throw new AuthTokenExpireException("El token expir�");
            }
            return true;
        }
        return false;
    }
}
