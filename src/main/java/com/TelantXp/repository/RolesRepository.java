package com.TelantXp.repository;

import org.springframework.data.repository.CrudRepository;

import com.TelantXp.entity.RolesEntity;

public interface RolesRepository extends CrudRepository<RolesEntity, Long>{
	RolesEntity findByName(String name);

}
