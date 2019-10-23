package com.pablo.cuentas.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@Component
@Order(0)
public class CuentasFilter implements Filter {

    @Value("${environment}")
    private String environment;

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

        if(httpRequest.getMethod().equals("OPTIONS") || !path.startsWith(context + "/actuator")){

        }
        else {
            System.out.println("{Request:" + path + ",Method:" + method + ",Token:" + authToken + ",Fecha: " + new Date() + "}");
        }

        filterChain.doFilter(servletRequest, response);
    }
}
