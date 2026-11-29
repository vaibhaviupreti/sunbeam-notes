package com.healthcare.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AppointmentRespDTO {
	private Long appointmentId;
	private LocalDateTime appointmentTS;
	private String firstName;
	private String lastName;
}
