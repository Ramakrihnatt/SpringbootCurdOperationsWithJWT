package com.TelantXp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.TelantXp.entity.TodoEntity;
import com.TelantXp.entity.UserEntity;

import java.util.List;


@Repository
public interface TodoRepository extends CrudRepository<TodoEntity,Long >{
   List<TodoEntity> findByUser(UserEntity user);
}