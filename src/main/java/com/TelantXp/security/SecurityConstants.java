package com.TelantXp.security;

import com.TelantXp.SpringApplicationContext;

import lombok.Data;


@Data
public class SecurityConstants {
	
	public static final String HEADER_STRING="Authorization";
	public static final String HEADER_PREFIX="Barear ";
	public static final String HEADER_USERID="UserId";
	public static final String HEADER_USERNAME="UserName";
	

	public static String getTokenSecret() {
		AppProperties appProperties = (AppProperties) SpringApplicationContext.getBean("AppProperties");
		return appProperties.getSecretToken();
	}
	
	public static String getTokenExpiration() {
		AppProperties appProperties = (AppProperties) SpringApplicationContext.getBean("AppProperties");
		return appProperties.getTokenExpiretionTime();
	}

}
