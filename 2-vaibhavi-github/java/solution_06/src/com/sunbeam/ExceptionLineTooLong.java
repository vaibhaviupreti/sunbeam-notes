package com.sunbeam;


public class ExceptionLineTooLong extends Exception {
	private String invalidField;
	private int invalidValue;
	public ExceptionLineTooLong(String invalidField, int invalidValue) {
		this.invalidField = invalidField;
		this.invalidValue = invalidValue;
	}
	public String getInvalidField() {
		return invalidField;
	}
	public void setInvalidField(String invalidField) {
		this.invalidField = invalidField;
	}
	public int getInvalidValue() {
		return invalidValue;
	}
	public void setInvalidValue(int invalidValue) {
		this.invalidValue = invalidValue;
	}
	@Override
	public String getMessage() 
	{
        return String.format("The string '%s' exceeds the limit of 80 characters. Length: %d", invalidField, invalidValue);
    }

	
}

	
	
	

	


