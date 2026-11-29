package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressRespDTO {
    private Long id;
    private String label;
    private String addressLine;
    private String city;
    private String state;
    private String pincode;
}
