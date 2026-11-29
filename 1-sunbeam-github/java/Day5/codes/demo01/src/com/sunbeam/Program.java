package com.sunbeam;
class Person{
	String name; 
	int age; 
	public Person() {
		// TODO Auto-generated constructor stub
	}
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	void showRecord() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
	
}
class Employee extends Person{
	int empid; 
	double salary;
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, int age, int empid, double salary) {
		super(name,age); 
		this.empid = empid;
		this.salary = salary;
	}
	void printRecord( ) {
		super.showRecord();
		System.out.println("Empid : "+empid);
		System.out.println("Salary : "+salary);
	}
}
public class Program {
	public static void main(String[] args) {
		Person p = new Employee("Ketan", 31, 1, 10000.00); // upcasting 
		System.out.println(p.name);// OK
		System.out.println(p.age);//OK
		Employee emp = (Employee) p; // downcasting 
		System.out.println(emp.name);
		System.out.println(emp.age);
		System.out.println(emp.empid);
		System.out.println(emp.salary);
	}
}




