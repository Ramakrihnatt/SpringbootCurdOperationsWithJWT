package com.TelantXp.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class AppProperties {
	@Autowired
	private Environment environment;
	
	public String getSecretToken() {
		
		return environment.getProperty("token.commonkey");
	}
	public String getTokenExpiretionTime() {
		return environment.getProperty("token.exprirationtime");
	}

}
