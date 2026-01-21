package com.projects.course_management.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.projects.course_management.model.Student;

@Service
public class StudentService {
    List<Student> students = new ArrayList<>(
        Arrays.asList(new Student(1, "Sarvesh", "AI"), new Student(2, "Reena", "ML"), new Student(3, "Radhi", "DS"))
    );

    public List<Student> getAllStudents() {
        return students;
    }
    public void addStudent(int rno, String name, String technology) {
        students.add(new Student(rno, name, technology));
    }
}