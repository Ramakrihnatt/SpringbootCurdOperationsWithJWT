package com.TelantXp.security;

import java.util.Collection;
import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.TelantXp.entity.AuthorityEntity;
import com.TelantXp.entity.RolesEntity;
import com.TelantXp.entity.UserEntity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
//this is for user Authority's purpose
public class Userprincipal implements UserDetails {

	UserEntity userEntity;
	
	@Autowired
	private String userId;

	private static final long serialVersionUID = 3279133221636822341L;

	public Userprincipal(UserEntity userEntity) {
		// TODO Auto-generated constructor stu
		super();
		this.userEntity = userEntity;
		this.userId = userEntity.getUserId();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() { // authorities (read, write,delete)

		Collection<GrantedAuthority> authorities = new HashSet<>();
		Collection<AuthorityEntity> authorityEntities = new HashSet<>();

		Collection<RolesEntity> roles = userEntity.getRoles();
		for (RolesEntity role : roles) {
			authorities.add(new SimpleGrantedAuthority(role.getName()));
			authorityEntities.addAll(role.getAuthorities());
		}

		authorityEntities.forEach((authorityEntity) -> {
			authorities.add(new SimpleGrantedAuthority(authorityEntity.getName()));
		});

		return authorities;
	}

	@Override
	public String getPassword() {

		return userEntity.getBcryptPassword();
	}

	@Override
	public String getUsername() {

		return userEntity.getEmail();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}
