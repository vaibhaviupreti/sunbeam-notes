package com.healthcare.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dtos.AppointmentResp;
import com.healthcare.dtos.BookAppointment;
import com.healthcare.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
	private final AppointmentRepository appointmentRepository;

	@Override
	public AppointmentResp bookAppointment(BookAppointment dto) {
		// 1. validate if doc &  patient exists
		//2. check if doc is available
		//3. create appointment entity -> establish E-R , set status...save
		//4. entity -> dto -> send it to the caller
		
		return null;
	}

}
