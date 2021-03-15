package com.insura.repos;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.insura.model.Course;

@Repository
public class CourseDao {
	
	@Autowired
	EntityManager em;
	
	@Transactional
	public void saveCourse(Course course){
		em.persist(course);
		em.flush();
	}
}
