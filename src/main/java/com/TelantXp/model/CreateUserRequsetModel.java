package com.TelantXp.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequsetModel {
	
	@NotNull(message="First Name can not be null")
	@Size(min=2, message="first name can not be less than two characters")
	private String firstName;
	
	@NotNull(message="last Name can not be null")
	@Size(min=2, message="last name can not be less than two characters")
	private String lastName;
	
	@NotNull(message="First Name can not be null")
	@Email
	private String email;
	
	@NotNull(message="Password can not be null")
	@Size(min=8,max=16, message="password must be 8 to 16 characters")
	private String password;

}
