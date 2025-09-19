package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entity.JobPosting;

public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {

}
