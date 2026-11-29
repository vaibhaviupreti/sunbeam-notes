package com.backend.dtos;

import java.time.LocalDate;

import com.backend.entities.VehicleCompany;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponseDTO {

	private Long id;
	private String model;
	private VehicleCompany company;
	private String vehicleRegNo;
	private String vehicleType;
	private LocalDate purchaseDate;

	// user info (safe, no recursion)
	private Long userId;
	private String userName;
}
