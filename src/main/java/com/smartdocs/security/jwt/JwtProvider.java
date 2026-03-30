package com.smartdocs.security.jwt;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.smartdocs.security.service.UserPrincipal;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtProvider {

	@Value("${com.smartdocs.jwtSecret}")
	private String jwtSecret;

	@Value("${com.smartdocs.jwtExpiration}")
	private int jwtExpiration;

	public String generateJwtToken(Authentication authentication, String ipAddress) {
		log.info("JwtProvider -> generateJwtToken");
		UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

		Claims claims = Jwts.claims().setSubject(userPrincipal.getUsername());
		claims.put("username", userPrincipal.getUsername());
		claims.put("role", userPrincipal.getRole());
		claims.put("email", userPrincipal.getEmail());

		return Jwts.builder().setSubject((userPrincipal.getUsername())).setClaims(claims).setIssuedAt(new Date())
				.setExpiration(new Date((new Date()).getTime() + jwtExpiration * 1000))
				.signWith(SignatureAlgorithm.HS512, jwtSecret + "_" + ipAddress).compact();
	}

	public String generateJwtTokenForMSAUser(UserPrincipal userprinciple, String ipAddress) {
		log.info("JwtProvider -> generateJwtTokenForMSAUser {}", userprinciple.getEmail());
		Claims claims = Jwts.claims().setSubject(userprinciple.getUsername());
		claims.put("username", userprinciple.getUsername());
		claims.put("role", userprinciple.getRole());
		claims.put("email", userprinciple.getEmail());

		return Jwts.builder().setSubject((userprinciple.getUsername())).setClaims(claims).setIssuedAt(new Date())
				.setExpiration(new Date((new Date()).getTime() + jwtExpiration * 1000))
				.signWith(SignatureAlgorithm.HS512, jwtSecret + "_" + ipAddress).compact();
	}

	public boolean validateJwtToken(String authToken, String ipAddress) {
		log.info("Ip Address to validate JWT Token is {}", ipAddress);
		try {
			Jwts.parser().setSigningKey(jwtSecret + "_" + ipAddress).parseClaimsJws(authToken);
			return true;
		} catch (io.jsonwebtoken.SignatureException e) {
			log.error("Invalid JWT signature -> Message: {} ", e.getMessage());
		} catch (MalformedJwtException e) {
			log.error("Invalid JWT token -> Message: {}", e.getMessage());
		} catch (ExpiredJwtException e) {
			log.info("Expired JWT token -> Message: {}", e.getMessage());
		} catch (UnsupportedJwtException e) {
			log.error("Unsupported JWT token -> Message: {}", e.getMessage());
		} catch (IllegalArgumentException e) {
			log.error("JWT claims string is empty -> Message: {}", e.getMessage());
		}

		return false;
	}

	public boolean validateJwtTokens(String authToken) {
		boolean status = false;
		try {
			log.info("Validating JWT token");
			Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(authToken);
			status = true;
		} catch (ExpiredJwtException | MalformedJwtException | SignatureException | UnsupportedJwtException
				| IllegalArgumentException e) {

			status = false;
		}
		return status;
	}


}