package com.insura.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.insura.config.JwtTokenUtil;
import com.insura.model.Responce;
import com.insura.model.Todo;
import com.insura.service.TodoService;

@RestController
@RequestMapping("/api/Todo")
public class TodoController {
	
	@Autowired
	JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	TodoService todoService;
	
	@Autowired
	Responce responce;
	
	@PostMapping("/savetodo")
	public ResponseEntity<Object> saveTodo(@Valid @RequestBody Todo todo) {
			
		responce = todoService.saveTodo(todo);
		if (responce.getStatusCode() == 200) {
			return new ResponseEntity<Object>(responce, HttpStatus.OK);
		} else if (responce.getStatusCode() == 400) {
			return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
		} else {
			responce.setError(true);
			responce.setStatusCode(500);
			responce.setResult("Internal Server Error");
			return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/updateTodo")
	public ResponseEntity updateTodo(@Valid @RequestBody Todo todo) {
		responce = todoService.updateTodo(todo);
		if (responce.getStatusCode() == 200) {
			return new ResponseEntity<Object>(responce, HttpStatus.OK);
		} else if (responce.getStatusCode() == 400) {
			return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
		} else {
			responce.setError(true);
			responce.setStatusCode(500);
			responce.setResult("Internal Server Error");
			return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getAllTodos")
	public ResponseEntity getAllTodos() {
		responce = todoService.getAllTodos();
		if (responce.getStatusCode() == 200) {
			return new ResponseEntity<Object>(responce, HttpStatus.OK);
		} else if (responce.getStatusCode() == 400) {
			return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
		} else {
			responce.setError(true);
			responce.setStatusCode(500);
			responce.setResult("Internal Server Error");
			return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
