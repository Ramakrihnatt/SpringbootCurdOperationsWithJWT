package com.TelantXp.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.TelantXp.dto.UserDto;


public interface UserService extends UserDetailsService {
	
	public UserDto saveUser(UserDto user);
	UserDto getUserDetailsByEmail(String email);
	UserDto getUserByUserID(String userId);
	public void deleteUserbyID(String UserId);
}
