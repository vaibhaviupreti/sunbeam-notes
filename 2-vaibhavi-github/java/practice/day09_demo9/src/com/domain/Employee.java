package com.domain;

import java.text.Format;

public class Employee {
	int empid;
	String name;
	double salary;
	
	public int getEmpid() {
		return empid;
	}
	public Employee() {
		//todo
	}
	public Employee(int empid, String name, double salary) {
		super();
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
		System.out.println("name updated ! set to " + name);
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
//	override equals
	@Override
	public boolean equals(Object obj) {
		if (this == null) 
			return false;
		if(this == obj)
			return true;
		if(!(obj instanceof Employee))
			return false; 		
		Employee other = (Employee) obj;
		if(this.empid == other.empid)  //obj can be null → Employee other = (Employee) obj; → NullPointerException
			return true;
		return false;
	}
	
	
	@Override
	public String toString() {
		return String.format("employee id: %d, employee name: %s, employee salary: %.2f", this.empid, this.name, this.salary);
	}
	

}
