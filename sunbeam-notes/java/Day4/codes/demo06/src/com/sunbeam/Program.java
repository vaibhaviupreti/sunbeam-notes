package com.sunbeam;

import static com.sunbeam.Chair.setPrice;
import static com.sunbeam.Chair.getPrice;
import static java.lang.Math.*; 

public class Program {
	public static double calcArea( double rad) {
		//return Math.PI * rad * rad;
		return PI * rad * rad;
	}
	public static void main(String[] args) {
		Chair c1 = new Chair(10, 20); 
		Chair c2 = new Chair(30, 40); 
		
		//c1.display();
		//c2.display();
		
		//Chair.setPrice(1000);
		setPrice(1000);
		
		//Chair.getPrice();
		//getPrice();
		
		double r = 3.1; 
		//double res = Program.calcArea(r);
		double res = calcArea(r);
		System.out.println("res : "+res);
	}

}
