package com.insura.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.GsonJsonParser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.insura.model.Course;
import com.insura.model.Responce;
import com.insura.repos.CourseDao;
import com.insura.repos.CourseRepository;

@RestController
@RequestMapping("/api/Course")
public class CourseController {
	
	@Autowired
	CourseRepository courseRepo;
	
	@Autowired
	CourseDao courseDao;
	
	@Autowired
	Responce responce;
	
	@GetMapping("/getCourseById/{id}")
	public ResponseEntity<Object> getAllCources(@PathVariable("id") Long id) {
		Optional<Course> course = courseRepo.findById(id);
		if (course != null) {
			responce.setError(false);             
			responce.setStatusCode(200);
			responce.setResult(course);
			return new ResponseEntity<Object>(responce, HttpStatus.OK);
		} else if (course == null) {
			responce.setError(true);
			responce.setStatusCode(400);
			responce.setResult("No Data Found");
			return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
		} else {
			responce.setError(true);
			responce.setStatusCode(500);
			responce.setResult("Internal Server Error");
			return new ResponseEntity<Object>(responce, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/saveCourse")
	public ResponseEntity<Object> saveCource(@RequestBody Course course) {
		try {
			System.out.println(course);
			courseRepo.save(course);
			responce.setError(false);
			responce.setStatusCode(200);
			responce.setResult("course saved successfully.");
			return new ResponseEntity<Object>(responce, HttpStatus.OK);
		} catch (Exception e) {
			responce.setError(true);
			responce.setStatusCode(400);
			String message = "failed to save course";
//			JsonObject convertedObject = new Gson().fromJson(message, JsonObject.class);
			responce.setResult(message);
			return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@PostMapping("/registerCourse")
	public ResponseEntity<Object> registerCourse(@RequestBody Course course) {
		try {
			System.out.println(course);
			courseDao.saveCourse(course);
			responce.setError(false);
			responce.setStatusCode(200);
			responce.setResult("course saved successfully.");
			return new ResponseEntity<Object>(responce, HttpStatus.OK);
		} catch (Exception e) {
			responce.setError(true);
			responce.setStatusCode(400);
			String message = "failed to save course";
//			JsonObject convertedObject = new Gson().fromJson(message, JsonObject.class);
			responce.setResult(message);
			return new ResponseEntity<Object>(responce, HttpStatus.BAD_REQUEST);
		}
		
	}
	
	
}
