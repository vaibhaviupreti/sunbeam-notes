package com.sunbeam;

import java.util.Date;

//Bounded generic types -- generic class with bounded type parameter(T)
class Box<T extends Number>
{
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	} 
	
}
public class Program {

	public static void main(String[] args) {
		Box<Integer> b1 = new Box<Integer>(); // Integer is a Number 
		b1.setObj(new Integer(10));
		System.out.println("r1 : "+b1.getObj());
		
		Box<Double> b2 = new Box<Double>(); // Double is a Number 
		b2.setObj(new Double(11.33));
		System.out.println("r2 : "+b2.getObj());
		
		Box<Number> b3 = new Box<Number>();  // Number 
		b3.setObj(new Long(11));
		System.out.println("r3 : "+b3.getObj()); 
		
		//Box<String> b4 = new Box<String>(); // String is not a Number 
		//Box<Boolean> b5 = new Box<Boolean>(); // Boolean is not a Number
		//Box<Object> b6 = new Box<Object>(); // Object is not a Number 
		//Box<Date> b7 = new Box<Date>(); // Date is not a Number 
		
		

	}

}
