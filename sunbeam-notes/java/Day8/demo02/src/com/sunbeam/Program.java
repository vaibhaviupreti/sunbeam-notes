package com.sunbeam;

public class Program {
	public static <T> void swap(T x , T y) {
		T temp = x; 
		x = y; 
		y = temp; 
		System.out.println("x : "+ x);
		System.out.println("y : "+ y);
	}
	public static void main(String[] args) {
		String s1 = "A"; 
		String s2 = "B"; 
		//swap(s1, s2);// T : String 
		
		Integer a = 10; 
		Integer b = 20; 
		//swap(a, b); 
		
		Integer i = 10; 
		Double d = 11.33; 
		//swap(i, d); // Number is common super-class of Integer and Double -- OK 
		//Program.<Double>swap(i, d); // T : Double 
	}

}
