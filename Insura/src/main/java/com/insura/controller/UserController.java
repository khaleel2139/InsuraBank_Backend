package com.insura.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@GetMapping(value="/welcome", produces = MediaType.TEXT_PLAIN_VALUE)
	public String welcome() {
		return "Welcome to dashboard";
	}
	
	
}
