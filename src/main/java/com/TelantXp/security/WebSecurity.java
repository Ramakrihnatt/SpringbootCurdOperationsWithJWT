package com.TelantXp.security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CorsConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.TelantXp.repository.UserRepository;
import com.TelantXp.service.UserService;

@Configuration
@EnableWebSecurity
public class WebSecurity {

	@Autowired
	UserService userService;
	@Autowired
	Environment environment;
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;
	@Autowired
	UserRepository repository;

	@Bean
	protected SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		AuthenticationManagerBuilder authenBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
		authenBuilder.userDetailsService(userService).passwordEncoder(bCryptPasswordEncoder);
		AuthenticationManager authenticationManager = authenBuilder.build();
		http.cors(cros -> cros.configurationSource(corsConfigurationSource())).csrf((csrf) -> csrf.disable())
				.authorizeHttpRequests(
						(authz) -> authz.requestMatchers(new AntPathRequestMatcher("/user/createuser")).permitAll()
						     
								// .requestMatchers(HttpMethod.DELETE,"/user/**").hasAnyRole("ADMIN") this is
								// not a good practice
								// so instead of this use preAuthorizes and postAuthorize
								.anyRequest().authenticated())
				.sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilter(new UserAuthenticationFilter(authenticationManager, userService, environment))
				.addFilter(new UserAuthorizationFilter(authenticationManager, environment, repository))
				.authenticationManager(authenticationManager);
		http.headers((header) -> header.frameOptions((frameOptions) -> frameOptions.sameOrigin()));

		return http.build();

	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

		final CorsConfiguration config = new CorsConfiguration();

		config.setAllowedOrigins(Arrays.asList("http://localhost:4200"));
		config.setAllowedMethods(Arrays.asList("POST", "GET", "OPTIONS",
				"DELETE", "PATCH","PUT"));
		config.setAllowCredentials(true);
		config.setAllowedHeaders(Arrays.asList("*"));
		config.setExposedHeaders(Arrays.asList("*"));

		final UrlBasedCorsConfigurationSource requset = 
				new UrlBasedCorsConfigurationSource();
		requset.registerCorsConfiguration("/**", config);

		return requset;
	}

}
