package com;

public class Employee {
	private int empID;
	private double salary;
	private String empName;	
	
	public Employee(int empID,String empName,double salary) {
		this.empID = empID;
		this.salary = salary;
		this.empName = empName;
	}
	
	public void displayEmp()
	{
		System.out.println("Employee ID: "+ empID);
		System.out.println("Employee name: "+ empName);
		System.out.println("Employee Salary: "+ salary);
	}

	public int getEmpID() {
		return empID;
	}

	public void setEmpID(int empID) {
		this.empID = empID;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}
	

}
