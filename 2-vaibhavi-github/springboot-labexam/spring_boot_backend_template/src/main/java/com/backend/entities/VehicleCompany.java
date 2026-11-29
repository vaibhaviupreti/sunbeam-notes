package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum VehicleCompany {
	 HERO,
	 HONDA,
	 BAJAJ,
	 TATA,
	 MAHINDRA;
	 
	 @JsonCreator
	    public static VehicleCompany fromString(String value) {
	        return VehicleCompany.valueOf(value.toUpperCase());
	    }
}
