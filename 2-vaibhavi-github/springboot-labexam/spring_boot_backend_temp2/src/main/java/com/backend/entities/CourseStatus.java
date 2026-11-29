package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum CourseStatus {
	 ACTIVE, INACTIVE;
	 @JsonCreator
	    public static CourseStatus fromString(String value) {
	        return CourseStatus.valueOf(value.toUpperCase());
	    }
}
