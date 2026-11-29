package com.healthcare.dao;

import com.healthcare.entities.Patient;

public interface PatientDao {
	
	String registerNewPatient(Patient patient);

	Patient getPatientSpecificDetails(Long userId);
}
