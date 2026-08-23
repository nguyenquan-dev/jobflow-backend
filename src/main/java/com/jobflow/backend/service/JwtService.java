package com.jobflow.backend.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.jobflow.backend.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	private final SecretKey signingKey;
	private final long expiration;
	
	public JwtService(@Value("${jwt.secret}") String secret
			         ,@Value("${jwt.expiration}") long expiration) {
		
		this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.expiration = expiration;
		
	}
	
	public String generateToken(User user) {
		
		Date now = new Date();
		Date expiry = new Date(now.getTime() + expiration);
				
		return Jwts.builder()
			       .subject(user.getEmail())
			       .claim("role", user.getRole().name())
			       .issuedAt(now)
			       .expiration(expiry)
			       .signWith(signingKey)
			       .compact();
		
	}
	
	public Claims extractAllClaims(String token) {
		
		return Jwts.parser()
				   .verifyWith(signingKey)
				   .build()
				   .parseSignedClaims(token)
				   .getPayload();
		
	}
	
	public String extractEmail(String token) {
		
		return extractAllClaims(token).getSubject();
		
	}

	public boolean isTokenValid(String token) {
		
		try {
			
			Claims claims = extractAllClaims(token);
			return claims.getExpiration().after(new Date());
			
		} catch (Exception e) {
			
			return false;
			
		}
	
	}
	
}
