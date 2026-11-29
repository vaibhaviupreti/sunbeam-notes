package com.sunbeam;
class Person{
	private String name; 
	private int age; 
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
class Employee{
	private String name; 
	private int age; 
	private int empid; 
	private double salary;
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, int age, int empid, double salary) {
		this.name = name;
		this.age = age;
		this.empid = empid;
		this.salary = salary;
	}
	void printRecord( ) {
		System.out.println("Name : "+name);
		System.out.println("Age : " +age);
		System.out.println("Empid : "+empid);
		System.out.println("Salary : "+salary);
	}
	
	
}
public class Program {

	public static void main(String[] args) {
		Employee emp = new Employee("Rahul", 31, 1, 1000.00); 
		emp.printRecord();
	}
	public static void main3(String[] args) {
		Employee emp = new Employee(); 
		emp.printRecord();
	}
	public static void main2(String[] args) {
		Person p = new Person("Rahul", 31); 
		p.showRecord();
	}
	public static void main1(String[] args) {
		Person p = new Person(); 
		p.showRecord();

	}

}
