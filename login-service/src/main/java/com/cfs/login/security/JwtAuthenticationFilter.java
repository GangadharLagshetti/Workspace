package com.cfs.login.security;

import java.io.IOException;
import java.util.Enumeration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private Logger logger = LoggerFactory.getLogger(OncePerRequestFilter.class);

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Log all headers for debugging
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames != null && headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            logger.info("Header: {} -> {}", headerName, request.getHeader(headerName));
        }

        // Get Authorization header
        String requestHeader = request.getHeader("Authorization");
        logger.info("Authorization header: {}", requestHeader);

        String username = null;
        String token = null;

        // Validate Bearer token
        if (requestHeader != null && requestHeader.startsWith("Bearer ")) {
            token = requestHeader.substring(7);
            try {
                username = jwtHelper.getUsernameFromToken(token);
            } catch (IllegalArgumentException e) {
                logger.error("Illegal argument while fetching username from token!", e);
            } catch (ExpiredJwtException e) {
                logger.error("JWT token is expired!", e);
            } catch (MalformedJwtException e) {
                logger.error("JWT token is malformed or invalid!", e);
            } catch (Exception e) {
                logger.error("Unexpected error during token parsing!", e);
            }
        } else {
            logger.warn("Authorization header is missing or invalid!");
        }

        logger.info("Username: {}, Authentication: {}", username,
                SecurityContextHolder.getContext().getAuthentication());

        // Authenticate user if username is not null and context is not already authenticated
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                logger.info("Token: {} UserDetails: {}", token, userDetails);

                if (jwtHelper.validateToken(token, userDetails)) {
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    logger.info("Authentication set for user: {}", username);
                } else {
                    logger.warn("Token validation failed for user: {}", username);
                }
            } catch (Exception e) {
                logger.error("Error during user authentication!", e);
            }
        }

        // Proceed with filter chain
        try {
            logger.info("Filter chain proceeded successfully for request: {}", request.getRequestURI());
            filterChain.doFilter(request, response);
            logger.info("after Filter chain proceeded successfully for request: {}", request.getRequestURI());
        } catch (Exception ex) {
        	ex.printStackTrace();
            logger.error("Exception during filter chain processing: ", ex);
            throw ex; // Re-throw the exception to ensure proper error handling.
        }
    }
}
