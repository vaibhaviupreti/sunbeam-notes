package com.backend.custom_exceptions;

//Invalid input / business rule violation
public class InvalidInputException extends RuntimeException {
 public InvalidInputException(String message) {
     super(message);
 }
}