package com.insura.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class CourseReview {
	
	@Id
	@GeneratedValue
	private long id;
	
	private String comment;
	
	private int rating;
	
	@ManyToOne
	private Course course;
	
	public CourseReview() {
	}

	public CourseReview(long id, String comment, int rating) {
		super();
		this.id = id;
		this.comment = comment;
		this.rating = rating;
	}

	public CourseReview(long id, String comment, int rating, Course course) {
		super();
		this.id = id;
		this.comment = comment;
		this.rating = rating;
		this.course = course;
	}

	@Override
	public String toString() {
		return "CourseReview [id=" + id + ", comment=" + comment + ", rating=" + rating + ", course=" + course + "]";
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}
	
	
}
