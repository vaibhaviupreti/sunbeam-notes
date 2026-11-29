package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		Shape rect = new Rectangle(10.00, 2.00); 
		System.out.println("Area : "+rect.calcArea());
		System.out.println("Peri : "+rect.calcPeri());
		
		Shape c = new Circle(3.0); 
		System.out.println("Area : "+c.calcArea());
		System.out.println("Peri : "+c.calcPeri());
		
		Square s = new Square(4.1); 
		System.out.println("Area : "+s.calcArea());
		System.out.println("Peri : "+s.calcPeri());

	}

}
