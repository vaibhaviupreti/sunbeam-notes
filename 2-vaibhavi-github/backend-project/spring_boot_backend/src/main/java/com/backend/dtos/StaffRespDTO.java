package com.backend.dtos;

import com.backend.entities.StaffRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffRespDTO {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private StaffRole role;
    private boolean active;
}
