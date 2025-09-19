package com.tka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tka.dao.JobPostingDaoImpl; // Ensure the package path is correct
import com.tka.dao.JobPostingRepository;
import com.tka.entity.JobPosting; // Assuming you have a JobPosting entity

import java.util.List;
import java.util.Optional;

@Service
public class JobPostingServiceImpl {

	 @Autowired
	    private JobPostingRepository jobPostingRepository;

	    // Method to create a new job posting
	    public String createJobPosting(JobPosting jobPosting) {
	        jobPostingRepository.save(jobPosting);
	        return "Job posting created successfully";
	    }

	    // Method to fetch all job postings
	    public List<JobPosting> getAllJobPostings() {
	        return jobPostingRepository.findAll();
	    }

	    // Method to update job posting details
	    public String updateJobPosting(JobPosting jobPosting) {
	        if (jobPostingRepository.existsById(jobPosting.getId())) {
	            jobPostingRepository.save(jobPosting);  // save acts as update if ID exists
	            return "Job posting updated successfully";
	        } else {
	            return "Job posting not found with ID: " + jobPosting.getId();
	        }
	    }

	    // Method to delete a job posting by ID
	    public String deleteJobPosting(Long id) {
	        if (jobPostingRepository.existsById(id)) {
	            jobPostingRepository.deleteById(id);
	            return "Job posting deleted successfully";
	        } else {
	            return "Job posting not found with ID: " + id;
	        }
	    }

	    // Optional: Method to get a job posting by ID (not in your service but helpful)
	    public JobPosting getJobPostingById(Long id) {
	        Optional<JobPosting> jobPosting = jobPostingRepository.findById(id);
	        return jobPosting.orElse(null);
	    }
}
