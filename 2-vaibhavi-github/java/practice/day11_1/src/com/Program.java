package com;

//helper class
class Shapes{
	public static double calcTotalArea(Shape[] arr) {
		double total = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			total = total + arr[i].calcArea(); 
		}
		return total; 
	}

public class Program {
	public static void main(String[] args) {
		
	}

}
