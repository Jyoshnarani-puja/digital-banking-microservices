package com.digitalbank.user_service.config;



import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig {
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf ->csrf.disable())
		.authorizeHttpRequests(auth -> auth
				.anyRequest().permitAll());
		return http.build();
		
	}

}
