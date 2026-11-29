package com.sunbeam.exceptions;

public class negativeValueException extends Exception{
	String invalidKey;
	double invalidValue;
	public negativeValueException(String invalidKey, double invalidValue) {
		super();
		this.invalidKey = invalidKey;
		this.invalidValue = invalidValue;
	}
	
//	override method getMessage from throwable
	@Override
	public String getMessage() {
		return String.format("%s %lf",invalidKey, invalidValue);
	}
	

}
