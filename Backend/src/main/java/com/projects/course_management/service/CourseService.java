package com.projects.course_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.projects.course_management.model.Course;
import com.projects.course_management.model.CourseRegistry;
import com.projects.course_management.repository.CourseRegistryRepository;
import com.projects.course_management.repository.CourseRepository;

@Service
public class CourseService {
    @Autowired
    CourseRepository courseRepository;
    @Autowired
    CourseRegistryRepository courseRegistryRepository;

    public List<Course> availableCourses() {
        return courseRepository.findAll();
    }
    public List<CourseRegistry> enrolledStudents() {
        return courseRegistryRepository.findAll();
    }
    public void enrollCourse(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry = new CourseRegistry(name, emailId, courseName);
        courseRegistryRepository.save(courseRegistry);
    }
}
