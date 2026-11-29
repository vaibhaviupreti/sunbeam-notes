package com.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.TrainerDTO;
import com.backend.entities.TrainerExpertise;
import com.backend.service.TrainerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/trainer")
@RequiredArgsConstructor
public class TrainerController {

    private final TrainerService trainerService;

    // List all trainers by expertise
    @GetMapping("/expertise/{expertise}")
    public ResponseEntity<?> getTrainersByExpertise(@PathVariable TrainerExpertise expertise) {
        try {
            List<TrainerDTO> trainers = trainerService.getTrainersByExpertise(expertise);
            return ResponseEntity.ok(trainers);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}