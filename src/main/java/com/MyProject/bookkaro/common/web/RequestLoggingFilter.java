package com.MyProject.bookkaro.common.web;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(1)
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log= LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {



        String requestId = request.getHeader("X-Request-ID");
        if (requestId == null || requestId.isBlank()) {
            requestId = java.util.UUID.randomUUID().toString();
            response.setHeader("X-Request-ID", requestId);
        }

        // Add the request ID to the MDC (Mapped Diagnostic Context) for logging purposes
        //thread local storage for logging, so that we can log the requestId in all the logs for this request
        MDC.put("requestId", requestId);
        //as a response(put this requestId in the response header so that client can use this requestId for debugging)
        response.setHeader("X-Request-ID", requestId);
        long start=System.nanoTime();
        try{
            filterChain.doFilter(request, response);
        }finally {
            long end = System.nanoTime();
            long durationInMillis = (end - start) / 1000000;
            MDC.put("durationInMillis", String.valueOf(durationInMillis));
            log.info("Request processed in {} ms", durationInMillis);
        }
        MDC.clear();
    }
}
