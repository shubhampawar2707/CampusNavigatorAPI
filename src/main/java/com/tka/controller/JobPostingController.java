package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tka.entity.JobPosting;
import com.tka.service.JobPostingServiceImpl;

@CrossOrigin("*")
@RestController
@RequestMapping("/job-postings")
public class JobPostingController {

    @Autowired
    private JobPostingServiceImpl jobPostingServiceImpl;

    // Create job posting
    @PostMapping("/createJob")
    public String createJob(@RequestBody JobPosting jobPosting) {
        return jobPostingServiceImpl.createJobPosting(jobPosting);
    }

    // Get all job postings
    @GetMapping("/allJobs")
    public List<JobPosting> getAllJobs() {
        return jobPostingServiceImpl.getAllJobPostings();
    }

    // Delete job posting by ID
    @DeleteMapping("/deleteJob/{id}")
    public String deleteJob(@PathVariable Long id) {
        return jobPostingServiceImpl.deleteJobPosting(id);
    }

    // Update job posting
    @PutMapping("/updateJob")
    public String updateJob(@RequestBody JobPosting jobPosting) {
        return jobPostingServiceImpl.updateJobPosting(jobPosting);
    }

    // (Optional) Get job posting by ID - useful for single view in frontend
    @GetMapping("/getJob/{id}")
    public JobPosting getJobById(@PathVariable Long id) {
        return jobPostingServiceImpl.getJobPostingById(id);
    }
}
