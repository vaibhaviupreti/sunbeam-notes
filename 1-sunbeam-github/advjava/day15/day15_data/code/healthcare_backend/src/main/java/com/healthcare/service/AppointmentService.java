package com.healthcare.service;

import com.healthcare.dtos.AppointmentResp;
import com.healthcare.dtos.BookAppointment;

public interface AppointmentService {

	AppointmentResp bookAppointment(BookAppointment dto);

}
