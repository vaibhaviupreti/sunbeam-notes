package com.healthcare.service;

import com.healthcare.dtos.PatientResp;

public interface PatientService {
 //get patient details by user id
	PatientResp getPatientDetailsByUserId(Long userId);
}
