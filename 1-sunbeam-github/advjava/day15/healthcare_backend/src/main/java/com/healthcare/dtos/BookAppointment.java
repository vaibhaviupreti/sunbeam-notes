package com.healthcare.dtos;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BookAppointment {
	private Long patientId;
	private Long doctorId;
	private LocalDateTime timeSlot;
}
