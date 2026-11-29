package com.sunbeam;

public class Program {
	//generic method using java.lang.Object -- till Java 1.4
	public static void printObjecArray(Object[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			//Integer ele = (Integer) arr[i]; // if ele is not a an Integer it will give class-cast Exception 
			System.out.println(arr[i]);
		}
	}
	//generic method using generic type param -- since Java 5.0
	public static <T> void printTypedArray( T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i]; 
			System.out.println(ele);
		}
	}
	// generic method using bounded generic type param -- since Java 5.0 
	public static <T extends Number> void printNumberArray( T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i]; 
			System.out.println(ele);
		}
	}
	public static void main(String[] args) {
		
		  /*
		  Object[] arr1 = {11,22,33,"44",55}; 
		  //printObjecArray(arr1);
		  
		  String[] arr2 = {"Rohan", "Ketan" , "Amit","Prashant","Pratik"}; 
		  printObjecArray(arr2);
		
		  */ 
		/* 
		String[] arr3 = {"Rohan", "Ketan" , "Amit","Prashant","Pratik"};
		//printTypedArray(arr3); // T : String 
		//Program.<Number>printTypedArray(arr3); // type-checking at compile time 
		
		Integer[] arr4 = {11,22,33,44,55}; 
		//printTypedArray(arr4); // T : Integer 
		
		
		Double[] arr5 = {1.1,2.1,3.1,4.1,5.1}; 
		//printTypedArray(arr5); // T : Double 
		Program.<Number>printTypedArray(arr5);	
		*/ 
		
		Integer[] arr5 = {11,22,33,44,55}; 
		printNumberArray(arr5); // T : Integer 
		
		Double[] arr6 = {1.1,2.1,3.1,4.1,5.1}; 
		Program.<Number>printNumberArray(arr6);
		
		
		
	}

}
