package com.cfs.login.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.cfs.login.security.JwtAuthenticationEntryPoint;
import com.cfs.login.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationEntryPoint point;

    @Autowired
    private JwtAuthenticationFilter filter;

    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        System.out.println("::: SecurityConfig Initialized :::");
        
        http.csrf(csrf -> csrf.disable())
        		//.cors(cors -> cors.disable())
		        .cors(cors -> cors.configurationSource(request -> {
		            var corsConfig = new org.springframework.web.cors.CorsConfiguration();
		            corsConfig.setAllowedOrigins(List.of("http://localhost:3000", "http://localhost:3005"));
		            corsConfig.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		            //corsConfig.setAllowedHeaders(List.of("*"));
		            corsConfig.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept"));
		            corsConfig.setAllowCredentials(false);
		            return corsConfig;
		        }))
                .authorizeHttpRequests(requests -> requests
                .requestMatchers("/auth/register", "/auth/login").permitAll() // Public Endpoints
                .requestMatchers("/api/users/current-user").authenticated()
                // No admin role exists yet, so user management is closed
                .requestMatchers("/api/users", "/api/users/**").denyAll()
                .anyRequest().authenticated())
                .exceptionHandling(ex -> ex.authenticationEntryPoint(point))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
        System.out.println("filter:: alaithe");
        return http.build();
    }
	
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(userDetailsService);
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
		return daoAuthenticationProvider;
	}
}
