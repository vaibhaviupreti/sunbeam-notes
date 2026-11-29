package com.sunbeam;

public class Program {
	public static void main(String[] args) throws CloneNotSupportedException {
		Person p1 = new Person("Nilesh", 78, 170, new Date(1, 1, 2020));
		Person p2 = (Person) p1.clone( ); 
		
		p1.getBirth().setDay(1);
		p1.getBirth().setMonth(2);
		p1.getBirth().setYear(2024);
		
		System.out.println(p1.toString());
		System.out.println(p2.toString());
	}
}
