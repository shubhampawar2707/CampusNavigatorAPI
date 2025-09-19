package com.tka.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tka.dao.StudentDaoImpl; // Ensure the package path is correct
import com.tka.dao.StudentRepository;
import com.tka.entity.Student; // Assuming you have a Student entity
import com.tka.model.LoginRequest;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl {

	@Autowired
    private StudentRepository studentRepository;

    // Authenticate student using email and password
    public Student authenticateStudent(LoginRequest loginRequest) {
        Student student = studentRepository.findByEmail(loginRequest.getUsername());
        if (student != null && student.getPassword().equals(loginRequest.getPassword())) {
            return student;
        }
        return null; // Invalid email or password
    }

    // Create a new student
    public String createStudent(Student student) {
        studentRepository.save(student);
        return "Student created successfully";
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.orElse(null);
    }

    // Update existing student
    public String updateStudent(Student student) {
        if (studentRepository.existsById(student.getId())) {
            studentRepository.save(student); // `save` will update if ID exists
            return "Student updated successfully";
        } else {
            return "Student not found with ID: " + student.getId();
        }
    }

    // Delete student by ID
    public String deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return "Student deleted successfully";
        } else {
            return "Student not found with ID: " + id;
        }
    }
}
