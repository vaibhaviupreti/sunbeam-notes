package com.app.fruits;

public class Orange extends Fruit{
//	ctor.. 
	public Orange(String color,double weight) {
		super("Orange",color,weight);
	}
//superclass method override
	public String taste() {
		return "Sour";
	}

}
