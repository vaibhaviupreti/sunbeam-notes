package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRespDTO {
    private Long id;
    private String name;
    private String phone;
    private String email;
}
