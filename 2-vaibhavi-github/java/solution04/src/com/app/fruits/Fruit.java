package com.app.fruits;

//methods of this class will be abstract so class is also abstract.
public abstract class Fruit {
//	fields and methods
	private String color;
	private double weight;
	private String name;
	private boolean isFresh;
	
//	ctor 
//	public Fruit(){};
	
//	ctor 2- parameterized
	public Fruit(String name, String color, double weight){
		this.name=name;
		this.color=color;
		this.weight=weight;
		this.isFresh=true; //user can be modify later
	};
//	
//public String getColor() {
//		return color;
//	}
//
//	public void setColor(String color) {
//		this.color = color;
//	}
//
//	public double getWeight() {
//		return weight;
//	}
//
//	public void setWeight(double weight) {
//		this.weight = weight;
//	}

	//required
	public String getName() {
		return name;
	}

//	public void setName(String name) {
//		this.name = name;
//	}
	
	//required
	public boolean getIsFresh() {
		return isFresh;
	}
	
	//required
	public void setIsFresh(boolean isFresh) {
		System.out.println("freshness stats changed");
		this.isFresh = isFresh;
	}

	//	method 1
	abstract public String taste(); //abstract method 
	
	//	method 2
	public String toString() {
		return "Name: " + name + ", color " + color + ", weight " + weight + "kg."
				+" Stale value: " + (isFresh ? "Fresh" : "Stale");
	}
//	end of methods.........
}
