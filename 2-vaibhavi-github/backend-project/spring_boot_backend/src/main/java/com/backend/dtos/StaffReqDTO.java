package com.backend.dtos;

import com.backend.entities.StaffRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffReqDTO {
    private String name;
    private String phone;
    private String email;
    private StaffRole role;
}
