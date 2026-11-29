package com.backend.service;

import java.util.List;
import com.backend.dtos.TrainerDTO;
import com.backend.entities.TrainerExpertise;

public interface TrainerService {

    // List all trainers by expertise
    List<TrainerDTO> getTrainersByExpertise(TrainerExpertise expertise);
}
