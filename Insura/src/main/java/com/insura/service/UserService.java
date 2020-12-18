package com.insura.service;

import org.springframework.stereotype.Service;

import com.insura.model.User;

@Service
public interface UserService {
	
	
	public String saveUser(User user);

}
