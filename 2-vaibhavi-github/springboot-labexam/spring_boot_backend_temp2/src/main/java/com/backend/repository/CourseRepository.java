package com.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Course;
import com.backend.entities.CourseMode;
import com.backend.entities.CourseStatus;
import com.backend.entities.Trainer;

public interface CourseRepository extends JpaRepository<Course, Long> {
 
    // List active courses from a trainer location
    List<Course> findByTrainerLocationAndStatus(String location, CourseStatus status);

    // Delete inactive courses of specific mode
    int deleteByStatusAndMode(CourseStatus status, CourseMode mode);

    // Find course by trainer id and course title (for updating fee)
    List<Course> findByTrainerIdAndTitle(Long trainerId, String title);
}