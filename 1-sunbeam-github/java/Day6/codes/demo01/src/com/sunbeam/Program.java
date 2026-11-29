package com.sunbeam;

import java.util.Objects;

class Employee{
	private String name; 
	private int empid; 
	private double salary; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, int empid, double salary) {
		this.name = name;
		this.empid = empid;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	// this = e1 
	// obj = e2 
	@Override
	public boolean equals(Object obj) {
		if(obj == null)
		  return false; 
		if(this == obj)
		  return true; 
		if(!(obj instanceof Employee))
			return false; 
		Employee other = (Employee) obj;// downcasting 
		if(this.empid == other.empid)
			return true; 
		return false; 
	}
	
	
}
public class Program {

	public static void main(String[] args) {
		Employee e1 = new Employee("Nilesh", 1, 1000.00); 
		Employee e2 = new Employee("Nilesh", 1, 1000.00);
		boolean flag = (e1 == e2); // comparing the references 
		//System.out.println("Res : "+flag);
	
		flag = (e1.equals(e2)); // Object class equals method will be called 
		// Object class equals method compares the references 
		// references cannot be same 
		//System.out.println("Res : "+flag);
		
		flag = (e1.equals(e2)); // Employee class equals method will be called 
		//System.out.println("Res : "+flag);
		
		//flag = (e1.equals(null)); // null comparison 
		//System.out.println("Res : "+flag);
		
		flag = (e1.equals(e1));  //same object 
		//System.out.println("Res : "+flag);
		
		flag = (e1.equals("Rohan")); // incompatible type 
		//System.out.println("Res : "+flag);
		
		flag = (Objects.equals(e1, e2)); 
		System.out.println("Res : "+flag);
	}

}
