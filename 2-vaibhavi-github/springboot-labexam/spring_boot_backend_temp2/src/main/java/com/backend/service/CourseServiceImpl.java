package com.backend.service;


import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.custom_exceptions.ResourceNotFoundException;
import com.backend.dtos.CourseCreateDTO;
import com.backend.dtos.CourseResponseDTO;
import com.backend.entities.Course;
import com.backend.entities.CourseMode;
import com.backend.entities.CourseStatus;
import com.backend.entities.Trainer;
import com.backend.repository.CourseRepository;
import com.backend.repository.TrainerRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final TrainerRepository trainerRepository;
    private final ModelMapper modelMapper;

    @Override
    public CourseResponseDTO createCourse(CourseCreateDTO dto) {

        Trainer trainer = trainerRepository.findById(dto.getTrainerId())
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id " + dto.getTrainerId()));

        Course course = modelMapper.map(dto, Course.class);
        course.setTrainer(trainer);

        Course savedCourse = courseRepository.save(course);

        CourseResponseDTO response = modelMapper.map(savedCourse, CourseResponseDTO.class);
        response.setTrainerName(trainer.getName());

        return response;
    }

    @Override
    public List<CourseResponseDTO> getActiveCoursesByLocation(String location) {

        List<Course> courses = courseRepository.findByTrainerLocationAndStatus(location, CourseStatus.ACTIVE);

        if(courses.isEmpty()) {
            throw new ResourceNotFoundException("No active courses found in location: " + location);
        }

        return courses.stream()
                .map(c -> {
                    CourseResponseDTO dto = modelMapper.map(c, CourseResponseDTO.class);
                    dto.setTrainerName(c.getTrainer().getName());
                    return dto;
                }).collect(Collectors.toList());
    }

//    @Override
//    public int deleteInactiveCoursesByMode(CourseMode mode) {
//
//        int deletedCount = courseRepository.deleteByStatusAndMode(CourseStatus.INACTIVE, mode);
//
//        if(deletedCount == 0) {
//            throw new ResourceNotFoundException("No inactive courses found for mode: " + mode);
//        }
//
//        return deletedCount;
//    }
    @Transactional
    public int deleteInactiveCoursesByMode(CourseMode mode) {
        int count = courseRepository.deleteByStatusAndMode(CourseStatus.INACTIVE, mode);

        if (count == 0) {
            throw new RuntimeException("No inactive courses found for mode: " + mode);
        }
        return count;
    }


    @Override
    public CourseResponseDTO updateCourseFee(Long trainerId, String title, double newFee) {

        List<Course> courses = courseRepository.findByTrainerIdAndTitle(trainerId, title);

        if(courses.isEmpty()) {
            throw new ResourceNotFoundException(
                "Course not found with title " + title + " for trainer id " + trainerId
            );
        }

        Course course = courses.get(0);
        course.setFee(newFee);
        Course updatedCourse = courseRepository.save(course);

        CourseResponseDTO dto = modelMapper.map(updatedCourse, CourseResponseDTO.class);
        dto.setTrainerName(updatedCourse.getTrainer().getName());

        return dto;
    }
}
