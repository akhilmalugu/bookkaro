package com.MyProject.bookkaro.common.web;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(2)
public class AdminKeyFilter  extends OncePerRequestFilter {

    @Value("${bookkaro.admin.key}")
    private String adminKey ;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
         if(!request.getRequestURI().startsWith("/admin")) {
            //do nothin as of now, we will implement this later
             filterChain.doFilter(request, response);
             return;
             }
         String headerAdminKey = request.getHeader("access-token");
         if(adminKey.equals(headerAdminKey)) {
                filterChain.doFilter(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
                response.setStatus(401);
         }
    }
}
