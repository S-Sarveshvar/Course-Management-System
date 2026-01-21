package com.projects.course_management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.projects.course_management.model.Student;
import com.projects.course_management.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    @PostMapping("/add/students")
    public void addStudent(@RequestParam int rno, @RequestParam String name, @RequestParam String technology) {
        studentService.addStudent(rno, name, technology);
    }
    
}
