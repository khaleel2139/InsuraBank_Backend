package com.insura.repository;

import org.springframework.stereotype.Repository;

import com.insura.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
