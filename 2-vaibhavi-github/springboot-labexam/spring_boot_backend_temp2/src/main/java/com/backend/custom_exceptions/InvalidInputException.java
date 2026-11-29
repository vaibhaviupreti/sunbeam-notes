package com.backend.custom_exceptions;

//import lombok.experimental.StandardException;

//@StandardException

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }
}