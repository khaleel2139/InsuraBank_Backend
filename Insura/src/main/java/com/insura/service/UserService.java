package com.insura.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insura.model.User;
import com.insura.repository.UserRepository;

@Service
public class UserService {
	
@Autowired
UserRepository userRepository;

public String saveUser(User user) {
	User userdata= userRepository.save(user);
	if(!userdata.equals(null)) {
		return "success";
	} else return "fail to save";
}
}
