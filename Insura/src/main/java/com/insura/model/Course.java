package com.insura.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String coursename;
	private int duration;
	private String courcetype;
	private Date startdate;
	
	@OneToMany(mappedBy = "course")
	private List<CourseReview> reviews = new ArrayList<>();

	public Date getStartdate() {
		return startdate;
	}

	public void setStartdate(Date startdate) {
		this.startdate = startdate;
	}

	public List<CourseReview> getReviews() {
		return reviews;
	}

	public void addReview(CourseReview review) {
		this.reviews.add(review);
	}
	
	public void removeReview(CourseReview review) {
		this.reviews.remove(review);
	}
	
	
	public Course() {
	}

	public Course(String coursename, int duration, String courcetype, Date startdate) {
		super();
		this.coursename = coursename;
		this.duration = duration;
		this.courcetype = courcetype;
		startdate = startdate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCoursename() {
		return coursename;
	}

	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public String getCourcetype() {
		return courcetype;
	}

	public void setCourcetype(String courcetype) {
		this.courcetype = courcetype;
	}
	

	@Override
	public String toString() {
		return "Course [id=" + id + ", coursename=" + coursename + ", duration=" + duration + ", courcetype="
				+ courcetype + ", startdate=" + startdate + ", ]";
	}
	
	

}
