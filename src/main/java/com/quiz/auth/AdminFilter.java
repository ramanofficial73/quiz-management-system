package com.quiz.auth;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Add CORS headers for all requests
        res.setHeader("Access-Control-Allow-Origin", "http://localhost:3001");
        res.setHeader("Access-Control-Allow-Credentials", "true");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "X-ADMIN-TOKEN, Content-Type, Accept");

        // Handle OPTIONS (preflight)
        if (req.getMethod().equalsIgnoreCase("OPTIONS")) {
            res.setStatus(HttpServletResponse.SC_OK);
            return;  // IMPORTANT: do not call chain
        }

        // Admin Token validation
        if (req.getRequestURI().startsWith("/api/admin")) {
            String token = req.getHeader("X-ADMIN-TOKEN");

            if (token == null || !token.equals("secret123")) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                res.getWriter().write("Unauthorized - Invalid Admin Token");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
