package com.healthcare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthcare.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long> {
//derived query to get patient details by user id
	// select p from Patient p where p.userDetails.id=:pid
	Optional<Patient> findByUserDetailsId(Long userId);
}
