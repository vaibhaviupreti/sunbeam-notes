package com.app.fruits;

public class Mango extends Fruit{
//	ctor of Apple
	public Mango(String color, double weight){
		super("Mango",color,weight);
	}
	
	
//	overrriding method: public String taste()
	@Override
	public String taste() {
//		System.out.println("taste method in Apple");
		return "sweet";
		
	}

}
