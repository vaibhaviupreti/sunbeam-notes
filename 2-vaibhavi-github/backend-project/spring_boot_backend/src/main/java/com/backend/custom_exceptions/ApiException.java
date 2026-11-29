package com.backend.custom_exceptions;

//Generic API exception
public class ApiException extends RuntimeException {
 public ApiException(String message) {
     super(message);
 }
}