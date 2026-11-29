package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum JobType {
	FULL_TIME, PART_TIME, CONTRACT;
	 
	 @JsonCreator
	    public static JobType fromString(String value) {
	        return JobType.valueOf(value.toUpperCase());
	    }

}
