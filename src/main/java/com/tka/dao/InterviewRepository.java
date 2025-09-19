package com.tka.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entity.Interview;

public interface InterviewRepository extends JpaRepository<Interview, Long>{
	
	List<Interview> findByStudentId(Long studentId);

    // ✅ Get all interviews for a specific job application
    List<Interview> findByJobApplicationId(Long jobApplicationId);

    // ✅ Get all interviews by interview status
    List<Interview> findByInterviewStatus(String interviewStatus);

    // ✅ Get all interviews sorted by date descending
    List<Interview> findAllByOrderByInterviewDateDesc();

    // ✅ Get all interviews for a student and specific status
    List<Interview> findByStudentIdAndInterviewStatus(Long studentId, String interviewStatus);

    // ✅ Custom: Get interviews between two dates
    List<Interview> findByInterviewDateBetween(java.sql.Date startDate, java.sql.Date endDate);

}
