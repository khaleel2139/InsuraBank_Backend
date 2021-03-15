package com.insura.controller;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insura.model.ForgotPassword;
import com.insura.model.JwtRequest;
import com.insura.model.Responce;
import com.insura.model.User;
import com.insura.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {

	@Autowired
	UserService userService;
	@Autowired
	Responce responce;

	@Autowired
	PasswordEncoder passwordEncoder;
	
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);

	@GetMapping(value = "/welcome", produces = MediaType.TEXT_PLAIN_VALUE)
	public String welcome() {
		return "Welcome to dashboard";
	}

	@PostMapping("/register")
	public ResponseEntity<Object> register(@Valid @RequestBody User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		responce = userService.saveUser(user);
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
	

	@PostMapping("/saveUser")
	public ResponseEntity<Object> saveUser(@Valid @RequestBody User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		int res = userService.saveUserData(user);
		if (res == 1) {
			return new ResponseEntity<Object>("User saved successfully", HttpStatus.OK);
		} else if (responce.getStatusCode() == 400) {
			return new ResponseEntity<Object>("User not saved", HttpStatus.BAD_REQUEST);
		} else {
			responce.setError(true);
			responce.setStatusCode(500);
			responce.setResult("Internal Server Error");
			return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}


	@PostMapping("/login")
	public ResponseEntity<Object> login(@RequestBody JwtRequest req) throws Exception {
		try {
			responce = userService.authenticate(req);
			if (responce.getStatusCode() == 200) {
				logger.info("responce status 200");
				return new ResponseEntity<Object>(responce, HttpStatus.OK);
			} else if (responce.getStatusCode() == 400) {
				logger.info("responce status 400");
				return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
			} else {
				return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (Exception e) {
			return new ResponseEntity<Object>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@PostMapping("/forgotPassword")
	public ResponseEntity<Object> forgotPassword(@Valid @RequestBody ForgotPassword fgtPassword) {
		try {
			responce = userService.forgotPassword(fgtPassword);
			if (responce.getStatusCode() == 200) {
				return new ResponseEntity<Object>(responce, HttpStatus.OK);
			} else if (responce.getStatusCode() == 400) {
				return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
			} else {
				return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (Exception e) {
			return new ResponseEntity<Object>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
