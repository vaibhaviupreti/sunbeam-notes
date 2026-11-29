package com.app.fruits;

public class Apple extends Fruit{
//	ctor of Apple
	public Apple(String color, double weight){
		super("Apple",color,weight);
	}
	
	
//	overrriding method: public String taste()
	@Override
	public String taste() {
//		System.out.println("taste method in Apple");
		return "sweet and sour";
		
	}

}
