package com.sunbeam;

public class Program {
	static int number = 10; // OK 
	public static void printNumber( ) {
		//static int number = 10; // NOT OK (it should be there inside class scope) 
		number++; 
		System.out.println("number : "+number);
	}
	public static void main(String[] args) {
		Program.printNumber();
		Program.printNumber();
		Program.printNumber();
	}

}
