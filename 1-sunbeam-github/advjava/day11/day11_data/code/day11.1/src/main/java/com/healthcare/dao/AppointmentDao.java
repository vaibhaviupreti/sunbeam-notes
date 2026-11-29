package com.healthcare.dao;

import java.time.LocalDateTime;
import java.util.List;

import com.healthcare.dtos.AppointmentRespDTO;

public interface AppointmentDao {

	String bookAppointment(Long docId, Long patientId, LocalDateTime ts);

	List<AppointmentRespDTO> getPatientUpcomingAppointments(Long patientId);

}
