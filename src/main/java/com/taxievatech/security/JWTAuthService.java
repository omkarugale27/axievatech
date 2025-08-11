package com.taxievatech.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthService extends OncePerRequestFilter {
	@Autowired
	private JWTUtility JWTUtility;

	@Autowired
	@Lazy
	private SecurityDetailsService securityDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (request.getRequestURI().contains("/auth")) {
			filterChain.doFilter(request, response);
			return;
		}
		String authTokenString = this.JWTUtility.getOriginalTokenWithoutBearer(request);
		String userName = JWTUtility.extractUserName(authTokenString);
		if (authTokenString != null && userName != null
				&& SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userDetails = securityDetailsService.loadUserByUsername(userName);
			System.out.println("userDetails : "+userDetails);
			System.out.println("userDetails : " + userDetails.getUsername());
			System.out.println("autherity : " + userDetails.getAuthorities());
			boolean validateToken = JWTUtility.validateToken(userDetails, authTokenString, userName);
			System.out.println("valid token : " + validateToken);
			if (validateToken) {
				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
						null, userDetails.getAuthorities());
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authToken);
				Authentication auth = SecurityContextHolder.getContext().getAuthentication();
				System.out.println("Final Security Context Auth: " + auth);
			}
		}
		filterChain.doFilter(request, response);
	}

}
