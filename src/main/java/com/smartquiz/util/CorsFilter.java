package com.smartquiz.util;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter("/*")
public class CorsFilter implements Filter {
    private static final String DEFAULT_FRONTEND_ORIGINS = "http://localhost:3000,http://localhost:5173";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String configuredOrigins = System.getenv("SMARTQUIZ_FRONTEND_ORIGIN");
        if (configuredOrigins == null || configuredOrigins.isBlank()) {
            configuredOrigins = DEFAULT_FRONTEND_ORIGINS;
        }

        String requestOrigin = req.getHeader("Origin");
        if (isAllowedOrigin(requestOrigin, configuredOrigins)) {
            res.setHeader("Access-Control-Allow-Origin", requestOrigin);
            res.setHeader("Access-Control-Allow-Credentials", "true");
            res.setHeader("Vary", "Origin");
        }
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization, X-Requested-With, Accept");
        res.setHeader("Access-Control-Max-Age", "3600");

        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            res.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isAllowedOrigin(String requestOrigin, String configuredOrigins) {
        if (requestOrigin == null) return false;
        if (requestOrigin.contains(".trycloudflare.com")) return true;
        for (String origin : configuredOrigins.split(",")) {
            if (requestOrigin.equals(origin.trim())) return true;
        }
        return false;
    }
}
