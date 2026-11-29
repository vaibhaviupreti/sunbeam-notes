package com.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthRespDTO {
    private String token;
    private Long userId;
    private String username;
    private String role;
}
