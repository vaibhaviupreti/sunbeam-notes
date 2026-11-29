package com.sunbeam;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//Generic class since Java 5.0
class Box<TYPE>
{
	private TYPE obj;

	public TYPE getObj() {
		return obj;
	}

	public void setObj(TYPE obj) {
		this.obj = obj;
	} 
	
}
public class Program {

	public static void main1(String[] args) {
		Box<Integer> b1 = new Box<Integer>();
		b1.setObj(new Integer(10));
		Integer r1 = b1.getObj(); 
		System.out.println("r1 : "+r1);
		
		Box<Double> b2 = new Box<Double>(); 
		b2.setObj(new Double(11.33));
		Double r2 = b2.getObj();
		System.out.println("r2 : "+r2);
		
		Box<String> b3 = new Box<String>(); 
		b3.setObj("Hello");
		String r3 = b3.getObj(); 
		System.out.println("r3 : " + r3);
		
		Box<Date> b4 = new Box<Date>(); 
		b4.setObj(new Date());
		Date r5 = b4.getObj(); 
		System.out.println("r4 : "+r5);
		
		Box<Integer> b5 = new Box<Integer>(); 
		//b5.setObj("123"); // Type checking done at compile time 
		
		//Box b6 = new Box(); //Box is a raw type
		//Object r6 = b6.getObj(); 
		

	}
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>( ); 
		list.add(10); 
		list.add(20); 
		list.add(30); 
		list.add(40); 
		//list.add("50"); // type-checking is done at compile time  
		
		for(Integer ele : list) {
			System.out.println(ele);
		}
	}

}




