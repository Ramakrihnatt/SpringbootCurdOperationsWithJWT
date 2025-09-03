package com.TelantXp.controller;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TelantXp.dto.TodoDto;
import com.TelantXp.dto.UserDto;
import com.TelantXp.globelexceptions.TodoNotFoundException;
import com.TelantXp.model.CreateTodoRequsetModel;
import com.TelantXp.model.TodoResponse;
import com.TelantXp.service.TodoService;
import com.TelantXp.service.UserService;

@RestController
@RequestMapping("/todo")
public class TodoController {
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	TodoService todoService;
	
	@Autowired
	UserService userService;

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/hello")
	public String helloTodo() {
		return "HelloTodo";
	}
	
//	@PreAuthorize("hasRole('ADMIN')") //for Single User
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')") //for multiple role

	@PostMapping("/createTodo")
	public ResponseEntity<TodoResponse> createTodo(@Validated @RequestBody CreateTodoRequsetModel createTodoRequsetModel ) {
		
		TodoDto todoDto = modelMapper.map(createTodoRequsetModel, TodoDto.class);
		
		TodoDto todo =  todoService.saveTodo(todoDto);
		
		TodoResponse todoResponse = modelMapper.map(todo, TodoResponse.class); 
		
		return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(todoResponse);
	}
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	@GetMapping("/getTodo/{id}")
	public ResponseEntity<TodoResponse> getTodo(@PathVariable Long id){
		    TodoDto todoDto = todoService.toDoFindById(id);
		    TodoResponse todoResponse = modelMapper.map(todoDto, TodoResponse.class);
		return ResponseEntity.ok().body(todoResponse);
		
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	@GetMapping("/getAllTodos")
	public ResponseEntity<List<TodoResponse>> getAllTodos(@RequestParam String userId){
		
		UserDto userDto = userService.getUserByUserID(userId);
		
		if(userDto==null) {
			  throw new RuntimeException("User Not Found");
		}
	
		 List<TodoDto> todoList = todoService.toDoFindAllTodos(userDto);
		 List<TodoResponse> todoResponses = new ArrayList<>();
		 
		 todoList.forEach(todoDto->{
			TodoResponse todoResponse = modelMapper.map(todoDto, TodoResponse.class);
			todoResponses.add(todoResponse);
		 });
		
		return ResponseEntity.ok().body(todoResponses);
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	@DeleteMapping("/deletetodo/{todoId}")
	public String deleteTodo(@PathVariable Long todoId) {
		    String TodoResponse = todoService.deletedTodo(todoId);
		return TodoResponse;
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
	@PutMapping("/updateTodo/{todoId}")
	public ResponseEntity<TodoResponse> updateTodo(@PathVariable Long todoId , @RequestBody CreateTodoRequsetModel createTodoRequsetModel ) throws TodoNotFoundException {
	System.out.println("UpdateTodo");
    TodoDto todoDto = modelMapper.map(createTodoRequsetModel, TodoDto.class);
    System.out.println(createTodoRequsetModel);
    todoDto = todoService.updateTodo(todoId, todoDto);
    TodoResponse todoResponse = modelMapper.map(todoDto, TodoResponse.class); 
		
		return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(todoResponse);
	}
	
	
}
