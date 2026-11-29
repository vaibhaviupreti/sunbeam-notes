package com.sunbeam;

import java.util.Arrays;
import java.util.Comparator;

class Person{
	private String name; 
	public Person() {
		// TODO Auto-generated constructor stub
	}
	public Person(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return String.format("%-20s",name); 
	}
	
}
class SortByName implements Comparator<Person>{

	@Override
	public int compare(Person x, Person y) {
		return x.getName().compareTo(y.getName()); 
	}
	
}
class SortById implements Comparator<Person>{

	@Override
	public int compare(Person p1, Person p2) {
		if(p1 instanceof Employee && p2 instanceof Employee) {
			Employee e1 = (Employee) p1;
			Employee e2 = (Employee) p2;
			return e1.getEmpid() - e2.getEmpid(); 
		}
		else if(p1 instanceof Student && p2 instanceof Student) {
			Student s1 = (Student) p1;
			Student s2 = (Student) p2;
			return s1.getRollNo() - s2.getRollNo(); 
		}
		else if(p1 instanceof Employee && p2 instanceof Student) {
			Employee emp1 = (Employee) p1;
			Student s2 = (Student) p2;
			return emp1.getEmpid() - s2.getRollNo(); 
		}
		else {
			Student s1 = (Student) p1;
			Employee emp2 = (Employee) p2;
			return s1.getRollNo() - emp2.getEmpid(); 
		}
	}
	
}
class Employee extends Person{
	private int empid; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name , int empid) {
		super(name); 
		this.empid = empid;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	@Override
	public String toString() {
		return String.format("%-20s%-10d",super.toString(),empid); 
	}
}
class Student extends Person{
	private int rollNo; 
	public Student() {
		// TODO Auto-generated constructor stub
	}
	public Student(String name , int rollNo) {
		super(name);
		this.rollNo = rollNo;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	@Override
	public String toString() {
		return String.format("%-20s%-10d",super.toString(),rollNo); 
	}
	
}
public class Program {
	public static Person[] getInstances( ) {
		Person[] arr = new Person[4]; 
		arr[0] = new Employee("Rohan", 3); 
		arr[1] = new Student("Amit", 2); 
		arr[2] = new Employee("Rahul", 1); 
		arr[3] = new Student("Sagar", 4); 
		return arr; 
	}
	public static void print(Person[] person) {
		for(Person p : person) {
			System.out.println(p.toString());
		}
	}
	public static void main(String[] args) {
		Person[] arr = Program.getInstances(); 
		//Arrays.sort(arr, new SortByName());
		Arrays.sort(arr, new SortById());
		Program.print(arr);
	}

}
