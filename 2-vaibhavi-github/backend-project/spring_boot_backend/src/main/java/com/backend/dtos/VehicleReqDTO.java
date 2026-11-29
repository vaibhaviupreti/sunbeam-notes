package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleReqDTO {
    private String numberPlate;
    private String type;
    private String capacity;
}
