package com.insura.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.insura.model.Todo;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long>{
	

}
