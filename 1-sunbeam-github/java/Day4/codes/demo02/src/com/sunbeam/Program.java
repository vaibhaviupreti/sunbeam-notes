package com.sunbeam;
class Circle{
	private double radius; 
	private final double PI = 3.14; // field init 
	
	public Circle(double radius) {
		this.radius = radius;
	}
	// object / instance init 
	{
		//PI = 3.14; // already init in field init -- NOT OK 
	}
	//ctor 
	public Circle() {
		//PI = 3.14; // already init in field init -- NOT OK
	}
	public void setRadius(double radius) {
		this.radius = radius;
	}
	public double calArea( ) {
		return PI * this.radius * this.radius; 
	}
	public double calPeri( ) {
		return 2 * PI * this.radius; 
	}
}
public class Program {

	public static void main(String[] args) {
		final int a = 10; // final variable init 
		//a = 20; // once final field is init we cannot modify it
		Circle c1 = new Circle(3.1); 
		//System.out.println("Area : "+c1.calArea());
		//System.out.println("Peri : "+c1.calPeri());
		
		final double rad = 5.1; 
		final Circle c2 = new Circle(rad); // reference is final
		c2.setRadius(7.1); // we can modify state of instance 
		//c2 = null; // NOT OK -- reference is final 
		//System.out.println("Area : "+c2.calArea());
		//System.out.println("Peri : "+c2.calPeri());
		
		//double final a = 33.33; // NOT OK 
	}

}



