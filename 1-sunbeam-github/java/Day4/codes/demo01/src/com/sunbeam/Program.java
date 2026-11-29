package com.sunbeam;

class MyClass{
	private int num1 = 10; // field init  
	private int num2 = 20; // field init 
	private int num3;
	private int num4;
	// object / instance init --- java 5.0 
	{
		num3 = 30; 
		System.out.println("initializer block -- 1");
	}
	// object / instance init --- java 5.0 
	{
		num4 = 40; 
		System.out.println("initializer block -- 2");
	}
	public MyClass() {
		this.num1 = 1000; 
		this.num2 = 2000; 
		System.out.println("Constructor");
	}
	public void display( ) {
		System.out.printf("num1 : %d\nnum2 : %d\nnum3 : %d\nnum4 : %d\n",num1,num2,num3,num4);
	}
}
public class Program {

	public static void main(String[] args) {
		MyClass obj = new MyClass(); 
		obj.display();//1000 2000 30 40 

	}

}
