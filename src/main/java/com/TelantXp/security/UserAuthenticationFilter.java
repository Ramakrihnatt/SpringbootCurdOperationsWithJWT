package com.TelantXp.security;

import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.TelantXp.SpringApplicationContext;
import com.TelantXp.dto.UserDto;
import com.TelantXp.model.LoginRequestModel;
import com.TelantXp.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UserAuthenticationFilter extends UsernamePasswordAuthenticationFilter {



	Environment environment;

//	UserService userService;

	UserAuthenticationFilter(AuthenticationManager authenticationManager, UserService userSer,
			Environment environment) {
		super(authenticationManager);

		this.environment = environment;

	}

	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
			throws AuthenticationException {

		try {
			LoginRequestModel creds = new ObjectMapper().readValue(request.getInputStream(), LoginRequestModel.class);

			return getAuthenticationManager().authenticate(
					new UsernamePasswordAuthenticationToken(creds.getEmail(), creds.getPassword(), Arrays.asList()));
		} catch (IOException e) {

			throw new RuntimeException(e);

		}

	}

	@Override
	protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
			Authentication authResult) throws IOException, ServletException {

		String email = ((Userprincipal) authResult.getPrincipal()).getUsername();

		UserDto userDetails = ((UserService) SpringApplicationContext.getBean("userServiceImpl"))
				.getUserDetailsByEmail(email);
		String commenKey = SecurityConstants.getTokenSecret();
		//Sha, Hs-52 - encryption algorithms
		SecretKey secrtkey = Keys.hmacShaKeyFor(commenKey.getBytes());
		//SecurityConstants securityConstants = (SecurityConstants) SpringApplicationContext.getBean("securityConstants");

		String token = Jwts.builder().claim("scope", authResult.getAuthorities()).subject(email)
				.issuedAt(Date.from(Instant.now()))
				.expiration(
						Date.from(Instant.now().plusSeconds(Long.parseLong(SecurityConstants.getTokenExpiration()))))
				.signWith(secrtkey).compact(); //build the token
		response.addHeader(SecurityConstants.HEADER_STRING, SecurityConstants.HEADER_PREFIX + token);
		response.addHeader(SecurityConstants.HEADER_USERID, userDetails.getUserId());
		response.addHeader(SecurityConstants.HEADER_USERNAME, userDetails.getFirstName());

	}

}
