package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum CourseMode {
	 ONLINE, OFFLINE;
	@JsonCreator
    public static CourseMode fromString(String value) {
        return CourseMode.valueOf(value.toUpperCase());
    }
}
