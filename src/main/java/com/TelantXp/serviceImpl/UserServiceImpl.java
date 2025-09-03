package com.TelantXp.serviceImpl;

import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.TelantXp.dto.UserDto;
import com.TelantXp.entity.RolesEntity;
import com.TelantXp.entity.UserEntity;
import com.TelantXp.repository.RolesRepository;
import com.TelantXp.repository.UserRepository;
import com.TelantXp.security.Userprincipal;
import com.TelantXp.service.UserService;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;

	@Autowired
	RolesRepository roleReoRepository;

	@Autowired
	ModelMapper modelMapper;

	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;

	@Override
	@Transactional
	public UserDto saveUser(UserDto user) {
		// TODO Auto-generated method stub

		user.setUserId(UUID.randomUUID().toString());
		user.setBcryptPassword(bCryptPasswordEncoder.encode(user.getPassword()));

		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

		UserEntity userEntity = modelMapper.map(user, UserEntity.class);

		Collection<RolesEntity> roles = new HashSet<>();

		for (String role : user.getRoles()) {
			RolesEntity roleEntity = roleReoRepository.findByName(role);
			if (roleEntity != null) {
				roles.add(roleEntity);
			}

		}
		userEntity.setRoles(roles);

		userRepository.save(userEntity);

		UserDto userDto = modelMapper.map(userEntity, UserDto.class);

		return userDto;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub

		UserEntity userEntity = userRepository.findByEmail(email);
		if (userEntity == null) {
			throw new UsernameNotFoundException("EmailNotFound");
		}

		return new Userprincipal(userEntity);
	}

	@Override
	public UserDto getUserDetailsByEmail(String email) {
		// TODO Auto-generated method stub
		UserEntity userEntity = userRepository.findByEmail(email);

		if (userEntity == null) {
			throw new UsernameNotFoundException("User not found with useremail: " + email);
		}

		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
		UserDto userDto = new ModelMapper().map(userEntity, UserDto.class);
		return userDto;
	}

	@Override
	public UserDto getUserByUserID(String userId) {
		UserEntity userEntity = userRepository.findByUserId(userId);

		if (userEntity == null) {
			throw new UsernameNotFoundException("User not found with userId: " + userId);
		}

		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
		UserDto userDto = new ModelMapper().map(userEntity, UserDto.class);
		return userDto;
	}

	@Override
	@Transactional
	public void deleteUserbyID(String userId) {
		UserEntity userEntity = userRepository.findByUserId(userId);

		if (userEntity == null) {
			throw new UsernameNotFoundException("User not found with userId: " + userId);
		}
		userRepository.deleteByUserId(userEntity.getUserId());

	}

}
