package com.TelantXp.security;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import com.TelantXp.entity.UserEntity;
import com.TelantXp.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UserAuthorizationFilter extends BasicAuthenticationFilter {
	

	UserRepository userRepository;

	Environment environment;

	public UserAuthorizationFilter(AuthenticationManager authenticationManager, Environment enviro,
			UserRepository userRepository) {
		super(authenticationManager);
		this.environment = enviro;
		this.userRepository = userRepository;
	}

	@SuppressWarnings("null")
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		String path = request.getServletPath();

		if (path.equals("/user/createuser")) {
			chain.doFilter(request, response);
			return;
		}
		String authorizationHeader = request.getHeader(SecurityConstants.HEADER_STRING);
		if (authorizationHeader == null || !authorizationHeader.startsWith(SecurityConstants.HEADER_PREFIX)) {
			chain.doFilter(request, response);
			return;
		}

		authorizationHeader = authorizationHeader.replace(SecurityConstants.HEADER_PREFIX, "").trim();
//		System.out.println("Token received: " + authorizationHeader);
		
		
        //this token is used set authentication in spring security context holder 
		//so you no need to authenticate the user every time and access the all api 
		UsernamePasswordAuthenticationToken token = getAuthentication(authorizationHeader);
		SecurityContextHolder.getContext().setAuthentication(token);
		chain.doFilter(request, response);
	}

	private UsernamePasswordAuthenticationToken getAuthentication(String token) {

		// i need common key here to extract the user for token

		String commenkey = SecurityConstants.getTokenSecret();

		SecretKey key = Keys.hmacShaKeyFor(commenkey.getBytes(StandardCharsets.UTF_8));
        //building this object
		Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
		String email = claims.getSubject();
		if (email != null) {
			UserEntity userEntity = userRepository.findByEmail(email);
			Userprincipal userprincipal = new Userprincipal(userEntity);
			return new UsernamePasswordAuthenticationToken(userprincipal, null, userprincipal.getAuthorities());
		}
		return null;
	}

}