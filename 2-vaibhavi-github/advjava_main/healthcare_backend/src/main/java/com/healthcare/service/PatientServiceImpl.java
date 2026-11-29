package com.healthcare.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.custom_exceptions.ResourceNotFoundException;
import com.healthcare.dtos.PatientResp;
import com.healthcare.entities.Patient;
import com.healthcare.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
	//ctor based D.I
	private final PatientRepository patientRepository;
	private final ModelMapper modelMapper;

	@Override
	public PatientResp getPatientDetailsByUserId(Long userId) {
		//1. get patient details
		Patient entity=patientRepository.findByUserDetailsId(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid user id to fetch patient specific details!!!!!"));
		//2. entity -> dto : ModelMapper
		return modelMapper.map(entity, PatientResp.class);
	}

}
