package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum CompanyIndustry {
	EDUCATION, 
	PHARMA, 
	HOSPITALITY, 
	IT,  
	BANKING, 
	HEALTHCARE;
	
	 @JsonCreator
	    public static CompanyIndustry fromString(String value) {
	        return CompanyIndustry.valueOf(value.toUpperCase());
	    }

}
