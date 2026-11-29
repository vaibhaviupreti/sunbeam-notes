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
		Person p = new Person("Rohan", 31); 
		Employee emp = (Employee) p; // downcasting --ClassCastException 
	}
	public static void main7(String[] args) {
		Person p = new Employee("Rohan", 31, 1, 1000.00); // upcasting 
//		System.out.println("Name : "+p.name); // OK 
//		System.out.println("Age : "+p.age);// OK
		Employee emp = (Employee) p; // downcasting
		System.out.println("Name : "+emp.name);
		System.out.println("Age : "+emp.age);
		System.out.println("Empid : "+emp.empid);
		System.out.println("Salary : "+emp.salary);
	}
	public static void main6(String[] args) {
		Employee emp = new Employee("Rohan", 31, 1, 1000.00);
//		System.out.println("Name : "+emp.name);
//		System.out.println("Age : "+emp.age);
//		System.out.println("Empid : "+emp.empid);
//		System.out.println("Salary : "+emp.salary);
		Person p = emp;  
//		System.out.println("Name : "+p.name); // OK 
//		System.out.println("Age : "+p.age);// OK 
		emp = (Employee) p; //downcasting 
		System.out.println("Name : "+emp.name);
		System.out.println("Age : "+emp.age);
		System.out.println("Empid : "+emp.empid);
		System.out.println("Salary : "+emp.salary);
	}
	public static void main5(String[] args) {
		Employee emp = new Employee("Rohan", 31, 1, 1000.00); 
//		System.out.println("Name : "+emp.name);
//		System.out.println("Age : "+emp.age);
//		System.out.println("Empid : "+emp.empid);
//		System.out.println("Salary : "+emp.salary);
		
		//Person p = (Person)emp; // upcasting
		Person p = emp; // upcasting
		System.out.println("Name : "+p.name);
		System.out.println("Age : "+p.age);
		//System.out.println("Empid : "+p.empid); // NOT OK 
		//System.out.println("Salary : "+p.salary);// NOT OK 
	}
	public static void main4(String[] args) {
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
