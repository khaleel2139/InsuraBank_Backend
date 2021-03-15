package com.insura.repos;

import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.insura.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

//	@Autowired
//	EntityManager entityManager;
	
//	public Course findById(Long id) {
//		return entityManager.find(Course.class, id);
//	}
//	
//	public void save(Course course) {
//		entityManager.persist(course);
//	}
	
}
