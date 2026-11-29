package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressReqDTO {
    private String label;
    private String addressLine;
    private String city;
    private String state;
    private String pincode;
}
