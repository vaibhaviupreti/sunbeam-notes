package com.backend.service;

import java.util.List;

import com.backend.dtos.CourseCreateDTO;
import com.backend.dtos.CourseResponseDTO;
import com.backend.entities.CourseMode;

public interface CourseService {

    CourseResponseDTO createCourse(CourseCreateDTO dto);

    List<CourseResponseDTO> getActiveCoursesByLocation(String location);

    int deleteInactiveCoursesByMode(CourseMode mode);

    CourseResponseDTO updateCourseFee(Long trainerId, String title, double newFee);
}