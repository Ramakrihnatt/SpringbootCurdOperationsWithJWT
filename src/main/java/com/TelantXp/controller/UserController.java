package com.TelantXp.controller;

import java.util.Arrays;
import java.util.HashSet;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TelantXp.dto.UserDto;
import com.TelantXp.model.CreateUserRequsetModel;
import com.TelantXp.model.UserResponseModel;
import com.TelantXp.service.UserService;
import com.TelantXp.shared.Roles;

@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true)
@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	ModelMapper modelMapper;

	@Autowired
	UserService userService;

	@PostMapping(value = "/createuser", consumes = { MediaType.APPLICATION_XML_VALUE,
			MediaType.APPLICATION_JSON_VALUE }, produces = { MediaType.APPLICATION_XML_VALUE,
					MediaType.APPLICATION_JSON_VALUE })

	public ResponseEntity<UserResponseModel> createUser(
			@Validated @RequestBody CreateUserRequsetModel createUserRequsetModel) {
  
		UserDto user = modelMapper.map(createUserRequsetModel, UserDto.class);
		user.setRoles(new HashSet<>(Arrays.asList(Roles.ROLE_USER.name())));
		userService.saveUser(user);

		UserResponseModel userResponseModel = modelMapper.map(user, UserResponseModel.class);

		return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(userResponseModel);

	}

	@GetMapping(value = "/getUser/{userId}")
	public ResponseEntity<UserResponseModel> getUser(@PathVariable String userId) {
		UserDto user = userService.getUserByUserID(userId);
		UserResponseModel response = modelMapper.map(user, UserResponseModel.class);
		return ResponseEntity.ok().body(response);

	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping(value = "/deleteUser/{userId}")
	public String deleteUser(@PathVariable String userId) {
		userService.deleteUserbyID(userId);
		return "user was Deleted";
	}

}
