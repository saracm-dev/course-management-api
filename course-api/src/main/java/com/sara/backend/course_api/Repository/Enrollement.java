package com.sara.backend.course_api.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Enrollement extends JpaRepository<Enrollement, Integer> {
    
    Optional<Enrollement> findById(int id);
    Optional<Enrollement> findByUserIdAndCourseId(int userId, int courseId);
    List<Enrollement> findByCourseId(int courseId);
    List<Enrollement> findByUserId(int userId);
}
