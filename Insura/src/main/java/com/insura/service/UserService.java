package com.insura.service;

import org.springframework.stereotype.Service;

import com.insura.model.JwtRequest;
import com.insura.model.Responce;
import com.insura.model.User;
import com.insura.model.UserDetails;

@Service
public interface UserService {
	
	
	public Responce saveUser(User user);
	
	public Responce authenticate(JwtRequest request);
	
	public Responce confirmUser();

}
