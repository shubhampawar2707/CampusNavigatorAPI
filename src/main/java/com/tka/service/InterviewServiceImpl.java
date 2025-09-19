package com.tka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.InterviewRepository;
import com.tka.dao.JobApplicationRepository;
import com.tka.dao.StudentRepository;
import com.tka.entity.Interview;
import com.tka.entity.InterviewRequestDTO;
import com.tka.entity.JobApplication;
import com.tka.entity.JobPosting;
import com.tka.entity.Student;
import com.tka.enums.InterviewMode;
import java.text.SimpleDateFormat;

@Service
public class InterviewServiceImpl {

	 @Autowired
	    private InterviewRepository interviewRepository;
	 @Autowired
	 private JobApplicationRepository jobApplicationRepository;
	 @Autowired
	 private StudentRepository studentRepository;
	 
	 @Autowired 
	 private EmailService emailService;

	    // Method to schedule a new interview
	 public String scheduleInterview(InterviewRequestDTO dto) {
		    Student student = studentRepository.findById(dto.getStudentId())
		            .orElseThrow(() -> new RuntimeException("Student not found"));

		    JobApplication jobApp = jobApplicationRepository.findById(dto.getJobApplicationId())
		            .orElseThrow(() -> new RuntimeException("Job Application not found"));

		    JobPosting jobPosting = jobApp.getJobPosting();

		    Interview interview = new Interview();
		    interview.setStudent(student);
		    interview.setJobApplication(jobApp);
		    interview.setInterviewDate(new java.sql.Date(dto.getInterviewDate().getTime()));
		    interview.setInterviewTime(dto.getInterviewTime());
		    interview.setInterviewStatus(dto.getInterviewStatus());
		    interview.setInterviewMode(InterviewMode.valueOf(dto.getInterviewMode().toUpperCase()));
		    interview.setInterviewLink(dto.getInterviewLink());
		    interview.setInterviewLocation(dto.getInterviewLocation());

		    interviewRepository.save(interview);

		    // 📧 Email content
		    String subject = "Interview Invitation";
		    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		    String formattedDate = dateFormat.format(dto.getInterviewDate());

		    // 🔤 HTML body
		    StringBuilder body = new StringBuilder();
		    body.append("<p>Dear <b>").append(student.getName()).append("</b>,</p>");
		    body.append("<p><b>Greetings from Campus Navigator Solutions Pvt. Ltd.</b></p>");

		    body.append("<p>Congratulations! Your interview has been scheduled for the <b>Software Developer </b> position at <b>")
		        .append(jobPosting.getCompanyName()).append("</b>.</p>");

		    body.append("<p><b>Interview Details:</b><br>");
		    body.append(" <b>Date:</b> ").append(formattedDate).append("<br>");
		    body.append(" <b>Time:</b> ").append(dto.getInterviewTime()).append("<br>");
		    body.append(" <b>Mode:</b> ").append(dto.getInterviewMode().toUpperCase()).append("<br>");

		    if (dto.getInterviewMode().equalsIgnoreCase("ONLINE")) {
		        body.append(" <b>Link:</b> <a href='").append(dto.getInterviewLink()).append("'>")
		            .append(dto.getInterviewLink()).append("</a><br>");
		    } else {
		        body.append(" <b>Location:</b> ").append(dto.getInterviewLocation()).append("<br>");
		    }
		    body.append("</p>");

		    body.append("<p><b>Job Details:</b><br>");
		    body.append(" <b>Company:</b> ").append(jobPosting.getCompanyName()).append("<br>");
		    body.append(" <b>Job Title:</b> ").append(jobPosting.getJobTitle()).append("<br>");
		    body.append(" <b>Description:</b> ").append(jobPosting.getJobDescription()).append("<br>");
		    body.append(" <b>Location:</b> ").append(jobPosting.getJobLocation()).append("<br>");
		    body.append(" <b>Salary Package:</b> ₹").append(jobPosting.getSalaryPackage()).append("<br>");
		    body.append(" <b>Eligibility:</b> ").append(jobPosting.getEligibilityCriteria()).append("</p>");

		    body.append("<p>If you have any queries or doubts regarding the interview, feel free to contact us:</p>");
		    body.append("<p>📞 <b>Phone:</b> +91-9325991107<br>");
		    body.append("📧 <b>Email:</b> <a href='mailto:support@campusnavigator.com'>support@campusnavigator.com</a></p>");

		    body.append("<p>Best of luck!<br><b>Campus Navigator Team</b></p>");
		    body.append("<p><img src='https://i.postimg.cc/RVn270g8/Footer-Banner.png' alt='Campus Navigator' style='width:100%; max-width:600px;'></p>");

		    // ✅ Send as HTML email
		    emailService.sendInterviewEmail(student.getEmail(), subject, body.toString(), true);

		    return "Interview scheduled successfully and email sent to " + student.getEmail();
		}





	    // Method to fetch all scheduled interviews
	    public List<Interview> getAllInterviews() {
	        return interviewRepository.findAll();
	    }

	    // Method to cancel an interview by ID
	    public String cancelInterview(Long id) {
	        try {
	            Optional<Interview> interviewOpt = interviewRepository.findById(id);
	            if (interviewOpt.isPresent()) {
	                interviewRepository.deleteById(id);
	                return "Interview canceled successfully";
	            } else {
	                return "Interview not found";
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Error canceling interview: " + e.getMessage();
	        }
	    }

	    // Method to update interview details
	    public String updateInterview(Interview interview) {
	        try {
	            if (interviewRepository.existsById(interview.getId())) {
	                interviewRepository.save(interview);
	                return "Interview updated successfully";
	            } else {
	                return "Interview not found";
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Error updating interview: " + e.getMessage();
	        }
	    }

}
