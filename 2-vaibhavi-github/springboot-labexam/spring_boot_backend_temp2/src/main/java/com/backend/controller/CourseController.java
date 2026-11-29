
package com.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.CourseCreateDTO;
import com.backend.dtos.CourseResponseDTO;
import com.backend.entities.Course;
import com.backend.entities.CourseMode;
import com.backend.entities.Trainer;
import com.backend.repository.TrainerRepository;
import com.backend.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // 1️⃣ Create new course
    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@RequestBody @Valid CourseCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.createCourse(dto));
    }


    // 2️⃣ List active courses by location
    @GetMapping("/active/location/{location}")
    public ResponseEntity<?> getActiveCoursesByLocation(@PathVariable String location) {
        try {
            List<CourseResponseDTO> courses = courseService.getActiveCoursesByLocation(location);
            return ResponseEntity.ok(courses);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // 3️⃣ Delete inactive courses by mode
    @DeleteMapping("/inactive/mode/{mode}")
    public ResponseEntity<?> deleteInactiveCoursesByMode(@PathVariable CourseMode mode) {
        try {
            int deletedCount = courseService.deleteInactiveCoursesByMode(mode);
            return ResponseEntity.ok(deletedCount + " inactive course(s) deleted for mode " + mode);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // 4️⃣ Update course fee by trainer id & course title
    @PutMapping("/updateFee")
    public ResponseEntity<CourseResponseDTO> updateCourseFee(
            @RequestParam Long trainerId,
            @RequestParam String title,
            @RequestParam double newFee) {

        return ResponseEntity.ok(courseService.updateCourseFee(trainerId, title, newFee));
    }
}

