package com.sunbeam;

import com.sunbeam.exceptions.negativeValueException;

public class Circle {
	double myX,myY,myDiameter;
	
	public Circle() {
		this.myX = 0;
		this.myY = 0;
		this.myDiameter = 100;
	}
	
	public Circle(double myX,double myY,double myDiameter) {
		this.myX = myX;
		this.myY = myY;
		this.myDiameter = myDiameter;
	}

	public double getMyX() {
		return myX;
	}

	public void setMyX(double myX) {
		this.myX = myX;
	}

	public double getMyY() {
		return myY;
	}

	public void setMyY(double myY) {
		this.myY = myY;
	}

	public double getMyDiameter() {
		return myDiameter;
	}

	public void setMyDiameter(double diameter) throws negativeValueException {
		if (diameter<0) throw new negativeValueException("Diameter value can not be negative.", diameter);
		else myDiameter = diameter;
	}
	
//	accessor methods

}
