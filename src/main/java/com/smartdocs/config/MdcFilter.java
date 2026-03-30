package com.smartdocs.config;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UrlPathHelper;

import com.smartdocs.security.service.UserPrincipal;

@Component
public class MdcFilter extends HttpFilter {

	private static final long serialVersionUID = 1L;

	@Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws IOException, ServletException {
        try {
        	
        	
        	try{Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
        		MDC.put("user", logedInUser .getEmail());
        	}catch(Exception ex) {
        		ex.getMessage();
        	}
        	MDC.put("path", new UrlPathHelper().getPathWithinApplication(request));
            MDC.put("requestId", getCorrelationId());
            filterChain.doFilter(request, response);
        } finally {
        	 MDC.remove("path");
            MDC.remove("requestId");
        }
    }

    private String getCorrelationId() {
        return UUID.randomUUID().toString();
    }
}

