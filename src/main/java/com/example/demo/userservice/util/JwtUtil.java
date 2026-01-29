package com.example.demo.userservice.util;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private Long expirationTime;
	
	
	public String generateToken(String email,String role,long userId)
	{
		
		Key key = Keys.hmacShaKeyFor(secret.getBytes());	
		return Jwts
				.builder()
				.setSubject(email)
				.claim("role", role)
				.claim("userId", userId)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+expirationTime))
				.signWith(key,SignatureAlgorithm.HS256)
				.compact();
				
	}
	
	
}
