package com.example.demo;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

	public final String secretkey="a8f9d2c4e6b1a9f0c3d7e5f8g2h4j6k8";

	public String generateToken(String username) {
		
		Key key = Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));


		return Jwts
			.builder()
			.setSubject(username)
			.setIssuedAt(new Date())
			.setExpiration(new Date(System.currentTimeMillis()+1000 * 60 *30))
			.addClaims(new HashMap<>())
			.signWith(key)
			.compact();
	   }
	
	
	private Key getSignedKey() {
		return Keys.hmacShaKeyFor(secretkey.getBytes());
	}	
	
	
	public Claims VerifySignatureAndClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSignedKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
	
	public String ExtractUsername(String token) {
		return VerifySignatureAndClaims(token).getSubject();
	}
	
	public Date getExpiration(String token) {
		return VerifySignatureAndClaims(token).getExpiration();
	}
	
	
	public boolean isTokenExpired(String token) {
		return getExpiration(token).before(new Date());
	}


	public boolean validateToken(String token, UserDetails userDetails) {
		
		final String username = ExtractUsername(token);

	    return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));

	}
}
