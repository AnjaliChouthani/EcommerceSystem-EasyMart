package com.example.demo.jwt;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class JwtUtil {
	
	
	@Value("${jwt.secret.key}")
	private String secretKey;
	
	@Value("${jwt.expiration.time}")
	private long expiryTime;
	
	
	private Key getSignKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}
	
	public String generateToken(UserDetails userDetails) {
		
		return Jwts.builder().
		setSubject(userDetails.getUsername()).
		setIssuedAt(new Date(System.currentTimeMillis())).
		setExpiration(new Date(System.currentTimeMillis()+ expiryTime)).
		signWith(getSignKey())
		.claim("role", userDetails.getAuthorities().iterator().next().getAuthority()).compact();	
}
	
	
	
	public boolean validateToken(String token,UserDetails userDetail) {
		log.info("Validating token {} ",userDetail);
		
	String userRole=	userDetail.getAuthorities().iterator().next().getAuthority();
	String username=extractUserName(token); String role=extractRole(token);
	Date date=extractExpirationTime(token);
		return userDetail.equals(username) && role.equals(userRole) && 
				date.after(new Date(System.currentTimeMillis()));
		
			
	}
	
	public String extractUserName(String token) {
		return extractClaimFromToken(token).getSubject();
	}
	
	
	public String extractRole(String token) {
		return extractClaimFromToken(token).get("role", String.class);
				
	}
	
	
	public Date extractExpirationTime(String token) {
		return extractClaimFromToken(token).getExpiration();
	}

	
	
	public Claims extractClaimFromToken(String Token) {
		log.info("Extracting claim from token {} ",Token);
		return Jwts.parser().setSigningKey(getSignKey()).build().parseClaimsJws(Token).getBody();
	}
}
