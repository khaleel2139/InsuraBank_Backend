package com.insura.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.insura.model.User;

@Repository("userRepository")
public interface UserRepository extends JpaRepository<User, Long> {

//	public User findByEmail(String email);

	User findByEmail(String email);

	Boolean existsByEmail(String email);
	
}
