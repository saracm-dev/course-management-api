package com.sara.backend.course_api.Repository;

import com.sara.backend.course_api.Model.Course;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    
    Optional<Course> findById(int id);
    Optional<Course> findByCode(String code);
    Optional<Course> findByName(String name);

}
