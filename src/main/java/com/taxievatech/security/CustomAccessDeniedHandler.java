package com.taxievatech.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.taxievatech.exception.APIService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

	@Autowired
	private JWTUtility jwtUtility;

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException {
		String originalTokenWithoutBearer = jwtUtility.getOriginalTokenWithoutBearer(request);
		String userName = this.jwtUtility.extractUserName(originalTokenWithoutBearer);
		APIService dto = new APIService();
		dto.setMessage("User " + userName + " not having access to perform this action...!");
		String json = new ObjectMapper().writeValueAsString(dto);
		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		response.setContentType("application/json");
		response.getWriter().write(json);
	}
}