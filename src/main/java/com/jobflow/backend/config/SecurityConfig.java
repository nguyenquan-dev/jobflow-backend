package com.jobflow.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.jobflow.backend.service.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {
	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	
	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
		
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
		
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		http.cors(cors -> {})
			.csrf(csrf -> csrf.disable())
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/api/auth/register/candidate"
								,"/api/auth/register/employer"
								,"/api/auth/login").permitAll()

				.requestMatchers(HttpMethod.GET, "/api/jobs/my").hasRole("EMPLOYER")

				.requestMatchers(HttpMethod.GET, "/api/jobs/*/applications").hasAnyRole("EMPLOYER", "ADMIN")

				.requestMatchers(HttpMethod.GET, "/api/jobs/**").permitAll()

				.requestMatchers(HttpMethod.POST, "/api/jobs/*/applications").hasRole("CANDIDATE")
				
				.requestMatchers(HttpMethod.GET, "/api/applications/me").hasRole("CANDIDATE")

				.requestMatchers(HttpMethod.GET, "/api/applications/employer").hasRole("EMPLOYER")
				
				.requestMatchers(HttpMethod.PATCH, "/api/applications/*/status").hasAnyRole("EMPLOYER", "ADMIN")
				
				.requestMatchers(HttpMethod.POST, "/api/jobs").hasAnyRole("EMPLOYER", "ADMIN")
			
				.requestMatchers(HttpMethod.PUT, "/api/jobs/**").hasAnyRole("EMPLOYER", "ADMIN")
				
				.requestMatchers(HttpMethod.DELETE, "/api/jobs/**").hasAnyRole("EMPLOYER", "ADMIN")
				
				.anyRequest().authenticated()
			)
			.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
		
			.exceptionHandling(
				ex -> ex.authenticationEntryPoint((request, response, authException) -> {
					response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
					response.setContentType("application/json");
					response.getWriter().write("""
						{
							"status": 401,
							"message": " Authentication required"
						}
						""");
				})
				
				.accessDeniedHandler((request, response, accessDeniedException) -> {
			        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			        response.setContentType("application/json");
			        response.getWriter().write("""
			            {
			                "status": 403,
			                "message": "Access denied"
			            }
			            """);
			    })				
			);
				
		return http.build();
		
	}
	
}
