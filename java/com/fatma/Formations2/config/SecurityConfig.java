


package com.fatma.Formations2.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;



import jakarta.servlet.http.HttpServletRequest;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
	@Autowired
	private AuthenticationConfiguration authenticationConfiguration;

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	    return config.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    JWTAuthenticationFilter jwtAuthenticationFilter = new JWTAuthenticationFilter(authenticationManager(authenticationConfiguration));
	    jwtAuthenticationFilter.setFilterProcessesUrl("/login"); // <-- your login endpoint

	    http.sessionManagement(session ->
	                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	        .csrf(csrf -> csrf.disable())
	        .cors(cors -> cors.configurationSource(request -> {
	            CorsConfiguration config = new CorsConfiguration();
	            config.setAllowedOrigins(List.of("*"));
	            config.setAllowedMethods(List.of("*"));
	            config.setAllowedHeaders(List.of("*"));
	            config.setExposedHeaders(List.of("Authorization"));
	            return config;
	        }))
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/login").permitAll() // <-- Allow access to login endpoint
	            .requestMatchers("/api/all/**").hasAnyAuthority("ADMIN", "USER")
	            .requestMatchers(HttpMethod.GET, "/api/getbyid/**").hasAnyAuthority("ADMIN", "USER")
	            .requestMatchers(HttpMethod.POST, "/api/addfor/**").hasAuthority("ADMIN")
	            .requestMatchers(HttpMethod.PUT, "/api/updatefor/**").hasAuthority("ADMIN")
	            .requestMatchers(HttpMethod.DELETE, "/api/delfor/**").hasAuthority("ADMIN")
	            .requestMatchers(HttpMethod.GET, "/api/thm/**").hasAnyAuthority("ADMIN","USER")
	            .requestMatchers(HttpMethod.GET, "/Formations/api/formthem/**").hasAnyAuthority("USER", "ADMIN")
	            .anyRequest().authenticated()
	        )
	        
	        .addFilter(jwtAuthenticationFilter) // <-- Add login filter
	        
	        .addFilterBefore(new JWTAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class); // <-- Add token checker

	    return http.build();
	}

	   
	  
	
	
	
  


}

