package com.TelantXp.dto;

import java.io.Serializable;
import java.util.Collection;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String userId;
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	private String BcryptPassword;
	private Collection<String> roles;

}