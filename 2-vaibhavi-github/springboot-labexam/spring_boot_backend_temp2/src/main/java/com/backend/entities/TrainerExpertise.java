

package com.backend.entities;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TrainerExpertise {
    JAVA,
    SPRING,
    PYTHON,
    DEVOPS;
	@JsonCreator
    public static TrainerExpertise fromString(String value) {
        return TrainerExpertise.valueOf(value.toUpperCase());
    }
}











