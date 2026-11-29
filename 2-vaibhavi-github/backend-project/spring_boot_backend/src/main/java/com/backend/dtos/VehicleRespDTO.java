package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleRespDTO {
    private Long id;
    private String numberPlate;
    private String type;
    private String capacity;
    private boolean active;
}
