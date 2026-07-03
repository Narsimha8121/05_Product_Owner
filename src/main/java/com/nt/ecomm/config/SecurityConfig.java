package com.nt.ecomm.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	  @Autowired
	  private  GatewayAuthFilter gatewayAuthenticationFilter;

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        System.out.println("=====SecurityConfig================");
	        return http
	                .csrf(csrf -> csrf.disable())
	                .sessionManagement(session ->
	                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	                .authorizeHttpRequests(auth -> auth
	                        .anyRequest().authenticated())
	                .addFilterBefore(gatewayAuthenticationFilter,
	                        org.springframework.security.web.authentication.
	                                UsernamePasswordAuthenticationFilter.class)
	                .build();
	    }
}