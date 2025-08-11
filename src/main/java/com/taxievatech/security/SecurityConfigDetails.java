package com.taxievatech.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

@Component
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfigDetails {

	@Autowired
	private JWTAuthService JWTAuthentication;

	@Autowired
	private CustomAccessDeniedHandler customAccessDeniedHandler;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf().disable()
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/auth/**").permitAll().anyRequest().authenticated())
				.exceptionHandling(ex -> ex.accessDeniedHandler(this.customAccessDeniedHandler)).httpBasic().disable(); // disable
		http.addFilterBefore(JWTAuthentication, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}

	@Bean
	public SecurityDetailsService securityDetailsService() {
		return new SecurityDetailsService();
	}

}
