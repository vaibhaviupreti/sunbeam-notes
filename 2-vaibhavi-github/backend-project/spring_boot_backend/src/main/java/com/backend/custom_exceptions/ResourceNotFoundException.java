package com.backend.custom_exceptions;

//Generic resource not found
public class ResourceNotFoundException extends RuntimeException {
 public ResourceNotFoundException(String message) {
     super(message);
 }
}
