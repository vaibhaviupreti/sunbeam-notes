package com.backend.custom_exceptions;
//Authentication failure
public class AuthenticationFailedException extends RuntimeException {
 public AuthenticationFailedException(String message) {
     super(message);
 }
}