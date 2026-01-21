package com.projects.course_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projects.course_management.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, String> {
    
}
