package com.healthcare.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.service.AppointmentService;
import com.healthcare.service.DoctorService;
import com.healthcare.service.PatientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AdminController {
	private final PatientService patientService;
	private final AppointmentService appointmentService;
	/*
	 * GET /admin/appointments
	 */

	@GetMapping("/appointments")
	public ResponseEntity<?> getAllAppointments() {
		ResponseEntity<?> responseEntity = ResponseEntity.ok(appointmentService.getAllAppointments());
		return responseEntity;
	}

	/*
	 * GET /admin/patients
	 */
	@GetMapping("/patients")
	public ResponseEntity<?> getAllPatients() {
		return ResponseEntity.ok(patientService.getAllPatients());
	}

}
