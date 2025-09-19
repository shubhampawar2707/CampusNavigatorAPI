package com.tka.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.JobApplicationDaoImpl;
import com.tka.dao.JobApplicationRepository;
import com.tka.dao.JobPostingRepository;
import com.tka.dao.StudentRepository;
import com.tka.entity.JobApplication;
import com.tka.entity.JobPosting;
import com.tka.entity.Student;
import com.tka.enums.ApplicationStatus;

@Service
public class JobApplicationServiceImpl {

	@Autowired
    private JobApplicationRepository jobApplicationRepository;
	private StudentRepository studentRepository;
	private JobPostingRepository jobPostingRepository;

    // Apply for a job
    public void applyForJob(JobApplication jobApplication) {
    	Student student = studentRepository.findById(jobApplication.getStudent().getId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        JobPosting jobPosting = jobPostingRepository.findById(jobApplication.getJobPosting().getId())
                .orElseThrow(() -> new RuntimeException("Job Posting not found"));

        JobApplication application = new JobApplication();
        application.setStudent(student);
        application.setJobPosting(jobPosting);
        application.setStatus(jobApplication.getStatus() != null ? jobApplication.getStatus() : ApplicationStatus.APPLIED);

        jobApplicationRepository.save(application);
    }

    // Update job application status
    public void updateApplicationStatus(Long id, String status) {
        Optional<JobApplication> optional = jobApplicationRepository.findById(id);
        if (optional.isPresent()) {
            JobApplication jobApplication = optional.get();
            jobApplication.setStatus(ApplicationStatus.valueOf(status));
            jobApplicationRepository.save(jobApplication);
        }
    }

    // Get all job applications
    public List<JobApplication> getAllApplications() {
        return jobApplicationRepository.findAll();
    }

    // Get job application by ID
    public JobApplication getApplicationById(Long id) {
        return jobApplicationRepository.findById(id).orElse(null);
    }

    // Delete a job application
    public String deleteApplication(Long id) {
        Optional<JobApplication> optional = jobApplicationRepository.findById(id);
        if (optional.isPresent()) {
            jobApplicationRepository.deleteById(id);
            return "Job Application Deleted";
        } else {
            return "Already Deleted";
        }
    }
}
