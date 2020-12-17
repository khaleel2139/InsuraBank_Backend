package com.insura.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.insura.model.Responce;
import com.insura.model.User;
import com.insura.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserService userService;
	@Autowired
	Responce responce;

	@GetMapping(value="/welcome", produces = MediaType.TEXT_PLAIN_VALUE)
	public String welcome() {
		return "Welcome to dashboard";
	}
	
	@PostMapping(value = "/register")
	public Responce register(@RequestBody User user) {
		System.out.println(user);
		String status = userService.saveUser(user);
		if (status.equals("success")) {
			responce.setStatusCode(200);
			responce.setError(false);
			responce.setResult(user);
			return responce;
		} else {
			responce.setStatusCode(400);
			responce.setError(true);
			responce.setResult(user);
			return responce;
		}
	}
	
	
}
