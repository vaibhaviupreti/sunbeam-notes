package com.healthcare.dtos;
/*
 * {
  "appointmentId": 10,
  "doctorName": "Dr. Priya Sharma",
  "appointmentDateTime": "2025-11-05T10:30:00",
  "status": "SCHEDULED",
  "message": "Appointment booked successfully appointment id ...."
}

 */

import com.healthcare.entities.Status;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class AppointmentResp {
	private Long appointmentId;
	private String firstName;
	private String lastName;
	private Status status;
	private String message;
}
