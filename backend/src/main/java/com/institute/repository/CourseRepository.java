package com.institute.repository;

import com.institute.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByIsActiveTrue();
    List<Course> findByCategoryAndIsActiveTrue(String category);
    
    @Query("SELECT c FROM Course c WHERE c.difficultyLevel = :level AND c.isActive = true")
    List<Course> findByDifficultyLevel(Course.DifficultyLevel level);
}