package com.backend.service;

import java.util.List;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.custom_exceptions.ResourceNotFoundException;
import com.backend.dtos.TrainerDTO;
import com.backend.entities.Trainer;
import com.backend.entities.TrainerExpertise;
import com.backend.repository.TrainerRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class TrainerServiceImpl implements TrainerService {

 private final TrainerRepository trainerRepository;
 private final ModelMapper modelMapper;

 @Override
 public List<TrainerDTO> getTrainersByExpertise(TrainerExpertise expertise) {

     List<Trainer> trainers = trainerRepository.findByExpertise(expertise);

     if(trainers.isEmpty()) {
         throw new ResourceNotFoundException("No trainers found with expertise: " + expertise);
     }

     return trainers.stream()
             .map(t -> modelMapper.map(t, TrainerDTO.class))
             .collect(Collectors.toList());
 }
}


