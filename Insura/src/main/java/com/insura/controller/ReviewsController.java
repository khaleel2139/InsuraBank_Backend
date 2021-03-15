package com.insura.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonObject;
import com.insura.model.Course;
import com.insura.model.CourseReview;
import com.insura.model.CourseReviewModel;
import com.insura.model.Responce;
import com.insura.repos.CourseRepository;
import com.insura.repos.ReviewsRepository;

@RestController
@RequestMapping("/api/Review")
public class ReviewsController {
	
	@Autowired
	Responce responce;
	
	@Autowired
	ReviewsRepository reviewsRepo;
	
	@Autowired
	CourseRepository courseRepo;

	
	@PostMapping("/saveReview")
	public Responce saveReview(@RequestBody CourseReviewModel review) {
		try {
			System.out.println(review);
			Course course= courseRepo.findById(review.getCourse_id()).orElse(new Course());
			
			CourseReview savereview = review.getReview();
			if (course != null) {
				savereview.setCourse(course);
				reviewsRepo.save(savereview);
				
				responce.setStatusCode(200);
				responce.setError(false);
				responce.setResult("Review saved successfully");
			}
			
			return responce;
		} catch (Exception e) {
			responce.setStatusCode(400);
			responce.setError(true);
			responce.setResult("Fail to save review");
			return responce;
			// TODO: handle exception
		}
	}
}
