package com.insura.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.insura.model.User;

@Repository("userRepository")
public interface UserRepository extends CrudRepository<User, Long> {

}
