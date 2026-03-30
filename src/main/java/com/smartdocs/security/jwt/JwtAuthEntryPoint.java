package com.smartdocs.security.jwt;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {
    
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException e) 
                        		 throws IOException, ServletException {
    	
        log.error("Unauthorized error. Message - {}", e.getMessage());
        if(e instanceof LockedException) {
        	 response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Account is locked");
        }
        else {
        	 response.sendError(HttpServletResponse.SC_UNAUTHORIZED, e.getMessage());
        }
       
    }
}