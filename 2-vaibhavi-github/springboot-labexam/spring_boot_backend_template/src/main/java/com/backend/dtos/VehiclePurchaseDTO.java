package com.backend.dtos;

import java.time.LocalDate;

import com.backend.entities.VehicleCompany;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehiclePurchaseDTO {

	@NotBlank(message = "Model cannot be blank")
	private String model;

	@NotNull(message = "Company is required")
	private VehicleCompany company;

	@NotBlank(message = "Vehicle registration number cannot be blank")
	@Size(min = 10, max = 10, message = "Vehicle number must be exactly 10 characters")
	private String vehicleRegNo;

	@NotBlank(message = "Vehicle type cannot be blank")
	private String vehicleType;

	@NotNull(message = "User id is required")
	private Long uid;

	@NotNull(message = "Purchase date is required")
	private LocalDate purchaseDate;
}
