package com.insura.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.insura.model.CourseReview;

@Repository
public interface ReviewsRepository extends JpaRepository<CourseReview, Long> {

}
