package com.TelantXp.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.TelantXp.dto.TodoDto;
import com.TelantXp.dto.UserDto;
import com.TelantXp.entity.TodoEntity;
import com.TelantXp.entity.UserEntity;
import com.TelantXp.globelexceptions.TodoNotFoundException;
import com.TelantXp.repository.TodoRepository;
import com.TelantXp.repository.UserRepository;
import com.TelantXp.security.Userprincipal;
import com.TelantXp.service.TodoService;

@Service
public class TodoServiceImpl implements TodoService{
	
	@Autowired
	TodoRepository todoRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	ModelMapper mapper;

	@Override
	public TodoDto saveTodo(TodoDto todoDto) {
		
		Authentication authentication = (Authentication) SecurityContextHolder.getContext().getAuthentication();
		String userId = ((Userprincipal)authentication.getPrincipal()).getUserId();
		TodoEntity todo =  mapper.map(todoDto, TodoEntity.class);
	    todo.setUser(userRepository.findByUserId(userId));
		todoRepository.save(todo);
		TodoDto todoResponse = mapper.map(todo, TodoDto.class); 
		return todoResponse;
	}

	@Override
	public TodoDto toDoFindById(Long id) {
		Optional<TodoEntity> entity = todoRepository.findById(id);
		if(entity.isPresent()) {
			TodoDto todo = mapper.map(entity, TodoDto.class);
			return todo;
		}
		return null;
	}

	@Override
	public List<TodoDto> toDoFindAllTodos(UserDto userDto) {
		
		UserEntity userEntity = userRepository.findByUserId(userDto.getUserId());
		List<TodoEntity> todoList = todoRepository.findByUser(userEntity);
		
		List<TodoDto> todoDtos = new ArrayList<>();
		todoList.forEach(todo->{
		  TodoDto todoDto =mapper.map(todo, TodoDto.class);
		  todoDtos.add(todoDto);
		});
		return todoDtos;
	}

	@Override
	public String deletedTodo(Long id) {
		todoRepository.deleteById(id);
		return "TodoWasDeleted";
	}

	@Override
	public TodoDto updateTodo(Long id, TodoDto todoDto) throws TodoNotFoundException {
	Optional<TodoEntity> todoEntity =	todoRepository.findById(id);
	if(todoEntity.isEmpty()) {
	 	throw new TodoNotFoundException("Todo Was Not Found");
	}
	//Updated Required Fields
	TodoEntity exstingTodo = todoEntity.get();
	exstingTodo.setName(todoDto.getName());
	exstingTodo.setDescrption(todoDto.getDescrption());
//	exstingTodo.setStartDate(exstingTodo.getStartDate());
	exstingTodo.setEndDate(todoDto.getEndDate());
	//Getting user
	Authentication authentication = (Authentication) SecurityContextHolder.getContext().getAuthentication();
	String userId = ((Userprincipal)authentication.getPrincipal()).getUserId();
	//Userlongineduser 
    exstingTodo.setUser(userRepository.findByUserId(userId));
    //updated todo 
	TodoEntity Todoresponse =  todoRepository.save(exstingTodo);
		return mapper.map(Todoresponse, TodoDto.class);
	}

	
	
}
