package com.sunbeam;

import java.util.Scanner;

public class Program {

	public static void main1(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the number  : ");
		int num = sc.nextInt(); 
		System.out.println("Square : "+ num * num);
		sc.close();

	}
	public static void main2(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter the number  : ");
		int num = sc.nextInt(); 
		System.out.println("Square : "+ num * num);
		sc.close();
		System.out.println("Resource closed...");
	}
	public static void main3(String[] args) {
		Scanner sc = new Scanner(System.in); 
		try {
			System.out.print("Enter the number  : ");
			int num = sc.nextInt(); 
			System.out.println("Square : "+ num * num);
			sc.close();
		}
		finally {
			sc.close(); 
			System.out.println("Resource closed..");
		}
	}
	public static void main4(String[] args) {
		// try-resource ---- java 7.0 
		try(Scanner sc = new Scanner(System.in)){
			System.out.print("Enter the number  : ");
			int num = sc.nextInt(); 
			System.out.println("Square : "+ num * num);
		}// sc.close() will be called automatically 
	}
	public static void main(String[] args) {
		// custom-resource class 
		class MyResource implements AutoCloseable{
			
			public MyResource() {
				System.out.println("MyResource created");
			}
			@Override
			public void close() {
				System.out.println("MyResource closed..");
				
			}
			
		}
		try(MyResource myResource = new MyResource()){
			System.out.println("MyResource used...");
		} //myResource.close() called automatically;  
		
	}

}
