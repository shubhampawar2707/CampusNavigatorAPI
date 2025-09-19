package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tka.entity.EmailRequest;
import com.tka.entity.Interview;
import com.tka.entity.InterviewRequestDTO;
import com.tka.service.EmailService;
import com.tka.service.InterviewServiceImpl;

@CrossOrigin("*")
@RestController
@RequestMapping("/interviews")
public class InterviewController {

    @Autowired
    private InterviewServiceImpl interviewServiceImpl;
    @Autowired
    private EmailService emailService;

    // Schedule a new interview
    @PostMapping("/scheduleInterview")
    public ResponseEntity<String> scheduleInterview(@RequestBody InterviewRequestDTO dto) {
        String response = interviewServiceImpl.scheduleInterview(dto);
        return ResponseEntity.ok(response);  // returns 200 OK with the message
    }


    // Get all scheduled interviews
    @GetMapping("/allInterviews")
    public List<Interview> getAllInterviews() {
        return interviewServiceImpl.getAllInterviews();
    }

    // Cancel an interview by ID
    @DeleteMapping("/cancelInterview/{id}")
    public String cancelInterview(@PathVariable Long id) {
        return interviewServiceImpl.cancelInterview(id);
    }

    // Update/reschedule an interview
    @PutMapping("/reschedule")
    public String updateInterview(@RequestBody Interview interview) {
        return interviewServiceImpl.updateInterview(interview);
    }
    
    @PostMapping("/send")
    public String sendEmail(@RequestBody EmailRequest emailRequest) {
        emailService.sendInterviewEmail(
                emailRequest.getTo(),
                emailRequest.getSubject(),
                emailRequest.getText(),true
        );
        return "Email sent successfully to " + emailRequest.getTo();
    }
}
