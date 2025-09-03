package com.TelantXp.service;

import java.util.List;

import com.TelantXp.dto.TodoDto;
import com.TelantXp.dto.UserDto;
import com.TelantXp.globelexceptions.TodoNotFoundException;

public interface TodoService {
	
	public TodoDto saveTodo(TodoDto todoDto);
	public TodoDto toDoFindById(Long id);
	public List<TodoDto> toDoFindAllTodos(UserDto userDto);
	public String deletedTodo(Long id);
	public TodoDto updateTodo(Long id,TodoDto todoDto) throws TodoNotFoundException;

}
