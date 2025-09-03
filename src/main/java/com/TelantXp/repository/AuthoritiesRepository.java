package com.TelantXp.repository;

import org.springframework.data.repository.CrudRepository;

import com.TelantXp.entity.AuthorityEntity;


public interface AuthoritiesRepository extends CrudRepository<AuthorityEntity, Long>{
	
     AuthorityEntity findByName(String name);
}
