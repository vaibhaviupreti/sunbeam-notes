package com.healthcare.service;

import java.util.List;

import com.healthcare.dtos.ApiResponse;
import com.healthcare.dtos.AppointmentResp;
import com.healthcare.dtos.BookAppointment;

public interface AppointmentService {

	AppointmentResp bookAppointment(BookAppointment dto);

	List<AppointmentResp> getPatientUpcomingAppointments(Long patientId);

	ApiResponse cancelDocAppointment(Long appointmentId, Long docId);

}
