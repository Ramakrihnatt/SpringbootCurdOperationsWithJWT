package com.TelantXp;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.TelantXp.entity.AuthorityEntity;
import com.TelantXp.entity.RolesEntity;
import com.TelantXp.entity.UserEntity;
import com.TelantXp.repository.AuthoritiesRepository;
import com.TelantXp.repository.RolesRepository;
import com.TelantXp.repository.UserRepository;
import com.TelantXp.shared.Roles;

import jakarta.transaction.Transactional;

@Component
public class InitialSetup {

	@Autowired
	AuthoritiesRepository authoritiesRepository;

	@Autowired
	RolesRepository rolesRepository;
	@Autowired
	UserRepository userRepository;
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;

	@Transactional
	@EventListener
	public void onApplicationEvent(ApplicationReadyEvent event) {
		System.out.println("Application Started....");

		AuthorityEntity readAuthority = createAuthority("READ_AUTHORITY");
		AuthorityEntity writeAuthority = createAuthority("WRITE_AUTHORITY");
		AuthorityEntity deleteAuthority = createAuthority("DELETE_AUTHORITY");
		createRole(Roles.ROLE_USER.name(), Arrays.asList(readAuthority, writeAuthority));

		RolesEntity roleAdmin = createRole(Roles.ROLE_ADMIN.name(),
				Arrays.asList(readAuthority, writeAuthority, deleteAuthority));
		
		if(roleAdmin == null) return;
		
		UserEntity adminUser = new UserEntity();
		adminUser.setFirstName("Ramakrishna");
		adminUser.setLastName("Thota");
		adminUser.setBcryptPassword(bCryptPasswordEncoder.encode("Ram@1234"));
		adminUser.setEmail("admin@Test.com");
		adminUser.setUserId(UUID.randomUUID().toString());
		adminUser.setRoles(Arrays.asList(roleAdmin));
		
		UserEntity alreadyStoredAdminUser = userRepository.findByEmail("admin@Test.com");
		if (alreadyStoredAdminUser == null) {
                 userRepository.save(adminUser);
		}

	}

	@Transactional
	private AuthorityEntity createAuthority(String name) {
		// TODO Auto-generated method stub
		AuthorityEntity authorityEntity = authoritiesRepository.findByName(name);
		if (authorityEntity == null) {

			authorityEntity = new AuthorityEntity(name);
			authoritiesRepository.save(authorityEntity);

		}
		return authorityEntity;

	}

	@Transactional
	private RolesEntity createRole(String name, Collection<AuthorityEntity> authorityEntities) {

		RolesEntity entity = rolesRepository.findByName(name);
		if (entity == null) {
			entity = new RolesEntity(name);
			entity.setAuthorities(authorityEntities);
			rolesRepository.save(entity);
		}

		return entity;

	}

}
