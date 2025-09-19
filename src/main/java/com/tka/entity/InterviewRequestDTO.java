package com.tka.entity;


import java.sql.Time;
import java.util.Date;


public class InterviewRequestDTO {
		
		private Long jobApplicationId;
	    private Long studentId;
	    private Date interviewDate;
	    private Time interviewTime;
	    private String interviewStatus;  // e.g. SCHEDULED, COMPLETED
	    private String interviewMode;    // ONLINE or OFFLINE
	    private String interviewLink;    // optional for ONLINE
	    private String interviewLocation;
		public Long getJobApplicationId() {
			return jobApplicationId;
		}
		public void setJobApplicationId(Long jobApplicationId) {
			this.jobApplicationId = jobApplicationId;
		}
		public Long getStudentId() {
			return studentId;
		}
		public void setStudentId(Long studentId) {
			this.studentId = studentId;
		}
		public Date getInterviewDate() {
			return interviewDate;
		}
		public void setInterviewDate(Date interviewDate) {
			this.interviewDate = interviewDate;
		}
		public Time getInterviewTime() {
			return interviewTime;
		}
		public void setInterviewTime(Time interviewTime) {
			this.interviewTime = interviewTime;
		}
		public String getInterviewStatus() {
			return interviewStatus;
		}
		public void setInterviewStatus(String interviewStatus) {
			this.interviewStatus = interviewStatus;
		}
		public String getInterviewMode() {
			return interviewMode;
		}
		public void setInterviewMode(String interviewMode) {
			this.interviewMode = interviewMode;
		}
		public String getInterviewLink() {
			return interviewLink;
		}
		public void setInterviewLink(String interviewLink) {
			this.interviewLink = interviewLink;
		}
		public String getInterviewLocation() {
			return interviewLocation;
		}
		public void setInterviewLocation(String interviewLocation) {
			this.interviewLocation = interviewLocation;
		}
	    
	    

}
