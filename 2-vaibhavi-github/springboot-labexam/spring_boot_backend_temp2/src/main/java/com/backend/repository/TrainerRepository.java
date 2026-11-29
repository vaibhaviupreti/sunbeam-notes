package com.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Trainer;
import com.backend.entities.TrainerExpertise;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {

    // List all trainers by expertise
    List<Trainer> findByExpertise(TrainerExpertise expertise);
//    Optional findById(Long id);

    // Optional: find by email if needed
    Optional<Trainer> findByEmail(String email);
}
