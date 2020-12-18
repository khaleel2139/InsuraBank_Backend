package com.insura.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insura.model.User;
import com.insura.repos.UserRepository;
import com.insura.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	public String saveUser(User user) {
			User userdata= userRepository.save(user);
			if(!userdata.equals(null)) {
				return "success";
			} else return "fail";
		}
}
