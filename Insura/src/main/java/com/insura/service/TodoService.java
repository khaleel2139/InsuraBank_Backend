package com.insura.service;

import org.springframework.stereotype.Service;

import com.insura.model.Responce;
import com.insura.model.Todo;

@Service
public interface TodoService {
	
	public Responce saveTodo(Todo todo);
	
	public Responce getAllTodos();
	
	public Responce updateTodo(Todo todo);
}
