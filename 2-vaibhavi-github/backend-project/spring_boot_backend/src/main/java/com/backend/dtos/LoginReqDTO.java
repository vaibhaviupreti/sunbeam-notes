package com.backend.dtos;

import lombok.Data;

@Data
public class LoginReqDTO {
    private String email;
    private String password;
}
