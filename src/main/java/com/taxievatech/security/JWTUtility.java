package com.taxievatech.security;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.taxievatech.entity.Employee;
import com.taxievatech.exception.JWTTokenException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JWTUtility {
	private static final String SECRET_KEY = "mysupersecretkeymysupersecretkey12345";
	private static final long EXPIRATION_TIME = 1000 * 60 * 60;

	private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	public String getToken(HttpServletRequest request) {
		String token = request.getHeader("Authorization");
		if (token == null)
			throw new JWTTokenException("Please pass the token...!");
		return token;
	}

	public String getOriginalTokenWithoutBearer(HttpServletRequest request) {
		String token = getToken(request);
		if (!token.startsWith("Bearer")) {
			throw new JWTTokenException("Invalid token...!");
		}
		String authTokenString = token.substring(7);
		return authTokenString;
	}


	public String getOriginalTokenWithoutBearer(String token) {
		if (!token.startsWith("Bearer")) {
			throw new JWTTokenException("Invalid token...!");
		}
		String authTokenString = token.substring(7);
		return authTokenString;
	}

	public String generateToken(Employee dto) {
		String compact = Jwts.builder().setSubject(dto.getName()).setIssuedAt(new Date()).setIssuedAt(new Date()).claim("empId", dto.getId()) // custom claim
				.setExpiration(new Date(System.currentTimeMillis() + (EXPIRATION_TIME)))
				.signWith(key, SignatureAlgorithm.HS256).compact();
		return compact;
	}

	public Claims getClamin(String token) {
		return Jwts.parser().setSigningKey(key).parseClaimsJws(token).getBody();
	}

	public String extractUserName(String token) {
		return getClamin(token).getSubject();
	}

	public boolean validateToken(UserDetails userDetails, String token, String userName) {
		System.out.println("getClamin(token).getExpiration() : " + getClamin(token).getExpiration());
		System.out.println("new Date() : " + new Date());
		if (userDetails.getUsername().equals(userName) && new Date().before(getClamin(token).getExpiration()))
			return true;
		else
			return false;
	}
}
