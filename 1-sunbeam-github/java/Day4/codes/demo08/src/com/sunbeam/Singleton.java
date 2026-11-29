package com.sunbeam;
/*
    * step 1: Write a class with desired fields and methods.
    * step 2: Make constructor(s) private.
    * step 3: Add a private static field to hold instance of the class.
    * step 4: Initialize the field to single object using 
       	      static field initializer or static block.
    * step 5: Add a public static method to return the object. 
  
 */
public class Singleton {
	//static -- single copy 
	private static Singleton obj; 
	
	//static block is used to init to static field 
	static {
		obj = new Singleton(); //static blocks are executed only once  
	}
	//ctor is private -- object not created outside the class  
	private Singleton() {
		// TODO Auto-generated constructor stub
	}
	public static Singleton getInstance() {
		return obj;
	}
}
