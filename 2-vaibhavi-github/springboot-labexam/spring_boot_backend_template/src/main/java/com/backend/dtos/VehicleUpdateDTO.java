package com.backend.dtos;

import java.time.LocalDate;

import com.backend.entities.VehicleCompany;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleUpdateDTO {

    @NotBlank(message = "Model cannot be blank")
    private String model;

    @NotNull(message = "Company cannot be null")
    private VehicleCompany company;

    @NotBlank(message = "Vehicle type cannot be blank")
    private String vehicleType;

    @NotNull(message = "Purchase date cannot be null")
    private LocalDate purchaseDate;
}
