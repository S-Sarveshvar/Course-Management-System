package com.projects.course_management.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import com.projects.course_management.model.Course;
import com.projects.course_management.model.CourseRegistry;
import com.projects.course_management.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class CourseController {
    @Autowired
    CourseService courseService;

    @GetMapping("courses")
    public List<Course> availableCourses() {
        return courseService.availableCourses();
    }

    @GetMapping("courses/enrolled")
    public List<CourseRegistry> enrolledStudents() {
        return courseService.enrolledStudents();
    }
    
    @PostMapping("courses/register")
    public String enrollCourse(@RequestParam("name") String name, @RequestParam("emailId") String emailId,  @RequestParam("courseName") String courseName) {
        courseService.enrollCourse(name, emailId, courseName);
        return "Congratulations! "+name+", Enrollment Successful for "+courseName;
    }
}
