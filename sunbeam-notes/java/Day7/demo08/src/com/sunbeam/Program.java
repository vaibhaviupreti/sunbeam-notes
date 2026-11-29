package com.sunbeam;

public class Program {
	//generic method using java.lang.Object -- till Java 1.4
	public static void printObjectArray(Object[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			//Integer ele = (Integer) arr[i];//if ele is not a an Integer -- class cast Exception 
			System.out.println(arr[i]);
		}
	}
	// generic method using generic type param -- since Java 5.0
	public static <T> void printTypeArray(T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i];  
			System.out.println(arr[i]);
		}
	}
	//generic method using bounded generic type param -- since Java 5.0
	public static <T extends Number> void printNumberArray(T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i];  
			System.out.println(arr[i]);
		}
	}
	public static void main(String[] args) {
		/* 
		//Object[] arr1 = {"11",22,33,44,55};  
		//printObjectArray(arr1);
		
		String[] arr2 = {"Prashant" , "Rohan" , "Omkar" , "Pratik" , "Rohan"}; 
		printObjectArray(arr2);
		*/ 
		
		/*
		String[] arr2 = {"Prashant" , "Rohan" , "Omkar" , "Pratik" , "Rohan"};
		printTypeArray(arr2); // T : String 
		
		Integer[] arr3 = {11,22,33,44,55}; 
		printTypeArray(arr3); // T : Integer 
		
		Double[] arr4 = {1.1,2.2,3.1,4.1}; 
		Program.<Number>printTypeArray(arr4); // T : Number 
		*/ 
		
		String[] arr2 = {"Prashant" , "Rohan" , "Omkar" , "Pratik" , "Rohan"};
		//printNumberArray(arr2); // T : String -- String is not a Number 
		// type-checking at compile time 
		
		Integer[] arr3 = {11,22,33,44,55}; 
		printNumberArray(arr3); // T : Integer -- Integer is a Number  
		
		Double[] arr4 = {1.1,2.2,3.1,4.1}; 
		Program.<Number>printNumberArray(arr4); // T : Number  
	}

}
