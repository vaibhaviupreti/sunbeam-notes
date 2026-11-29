package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerReqDTO {
    private String name;
    private String phone;
    private String email;
    private String password; 
}
