package com.healthcare.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.dtos.ApiResponse;
import com.healthcare.dtos.BookAppointment;
import com.healthcare.service.AppointmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {
	//depcy
	private final AppointmentService appointmentService;
	/*
	 * Desc - Book Appointment
	 * URI - /appointments
	 * Method - POST
	 * Payload - {patientId, docId , TS} request body -> BookAppointment : DTO
	 * Success Resp - SC 201 , Appointment resp dto
	 * Error Resp - SC 400 + ApiResp - status : failed
	 */
	@PostMapping
	public ResponseEntity<?> bookPatientAppointment(@RequestBody BookAppointment dto)
	{
		System.out.println("in book appointment "+dto);
		try {
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(appointmentService.bookAppointment(dto));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse("Failed", e.getMessage()));
		}
	}

}
