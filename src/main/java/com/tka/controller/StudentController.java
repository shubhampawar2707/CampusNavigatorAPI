package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tka.entity.Student;
import com.tka.model.LoginRequest;
import com.tka.service.StudentServiceImpl;

@CrossOrigin("*")
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentServiceImpl studentServiceImpl;

    @PostMapping("/register")
    public String registerStudent(@RequestBody Student student) {
        return studentServiceImpl.createStudent(student);
    }

    @GetMapping("/allStudents")
    public List<Student> getAllStudents() {
        return studentServiceImpl.getAllStudents();
    }

    @DeleteMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return studentServiceImpl.deleteStudent(id);
    }

    @PutMapping("/updateStudent")
    public String updateStudent(@RequestBody Student student) {
        return studentServiceImpl.updateStudent(student);
    }

    @GetMapping("/getStudent/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentServiceImpl.getStudentById(id);
    }

    @PostMapping("/login")
    public Student login(@RequestBody LoginRequest loginRequest) {
        return studentServiceImpl.authenticateStudent(loginRequest);
    }
}
