package com.TelantXp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TelantXp.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
   UserEntity findByEmail(String email);

   UserEntity findByUserId(String userId);
   void deleteByUserId(String userId);
}
