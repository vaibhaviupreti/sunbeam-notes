package com.sunbeam;
import java.util.Scanner;

import com.sunbeam.exceptions.negativeValueException;

public class TestCircle{
	public static void main(String[] args){
//		getting values from user
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter point x: ");
		double xCoordinate = sc.nextDouble();
		
		System.out.println("Enter point y: ");
		double yCoordinate = sc.nextDouble();
		
		System.out.println("Enter diameter: ");	
		double diameter = sc.nextDouble();
		
//		init circle with values
		Circle c1 = new Circle();
		c1.setMyX(xCoordinate);
		c1.setMyY(yCoordinate);
		try {
			c1.setMyDiameter(diameter);
		} catch (negativeValueException e) {
			// TODO Auto-generated catch block
			System.out.println("exception...");
//			e.printStackTrace();
		}
		
		System.out.println("Circle's co-ordinates = "  + c1.getMyX() + "," + c1.getMyX() + ". My diameter: " + c1.getMyDiameter());
//		Circle c2 = new Circle(1,2,-2.05);
	}

}
