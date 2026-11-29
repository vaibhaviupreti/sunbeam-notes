package com.sunbeam;

public class Human {
	//fields 
	private int age , weight , height;

	public Human(int age, int weight, int height) {
		this.age = age;
		this.weight = weight;
		this.height = height;
	} 
	// getters / setters 
	public void display( ) {
		System.out.printf("Age : %d weight : %d height : %d\n",age,weight,height);
	}
	
	
}
