package com.insura.model;

import org.springframework.stereotype.Component;

@Component
public class CourseReviewModel {

	private long course_id;
	private CourseReview review;
	
	public CourseReviewModel() {}
	public CourseReviewModel(long course_id, CourseReview review) {
		super();
		this.course_id = course_id;
		this.review = review;
	}
	public long getCourse_id() {
		return course_id;
	}
	public void setCourse_id(long course_id) {
		this.course_id = course_id;
	}
	public CourseReview getReview() {
		return review;
	}
	public void setReview(CourseReview review) {
		this.review = review;
	}
	@Override
	public String toString() {
		return "CourseReviewModel [course_id=" + course_id + ", review=" + review + "]";
	}
	
	
}
