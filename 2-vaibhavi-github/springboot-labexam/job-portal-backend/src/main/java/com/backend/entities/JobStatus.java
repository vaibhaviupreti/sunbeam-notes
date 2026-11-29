package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum JobStatus {
	AVAILABLE, UNAVAILABLE;
	 
	 @JsonCreator
	    public static JobStatus fromString(String value) {
	        return JobStatus.valueOf(value.toUpperCase());
	    }
}
