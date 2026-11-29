package com.sunbeam;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

class Employee{
	private int id;
	private String name;
	private double salary;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.format("%d %s %f",id,name,salary);
	}
}

public class Program {
	static Scanner sc = new Scanner(System.in);
	public static List <Employee> employeesList =new ArrayList<>();
	static int[] empid = new int[1];
	
	public static int menuList() {
		System.out.println("0.Exit");
		System.out.println("1.Add Employee");
		System.out.println("2.Find Employee");
		System.out.println("3.Remove Employee");
		System.out.println("4.Update Employee");
		System.out.println("5.Print Employee[ Sorted ]");
		System.out.println("6.Write Record");
		System.out.println("7.Read Record");
		System.out.print("Enter the choice : ");
		return sc.nextInt();
	}
	
	public static void addEmployee(Employee[] arr) {
		for(Employee e: arr) {
			employeesList.add(e);
		}
		for(Em)
	}
	
	public static void acceptRecord(int[] empid) {
		System.out.print("Enter id: ");
		empid[0] = sc.nextInt();
	}
		
	
	public static Employee[] getEmployees(){
		Employee[] arr = new Employee[4]; 
		arr[0] = new Employee(3, "Aditya", 3000.00); 
		arr[1] = new Employee(2, "Rahul", 4000.00); 
		arr[2] = new Employee(1, "Pratik", 2000.00); 
		arr[3] = new Employee(4, "Kunal", 1000.00);
		return arr;
	}
	
	public static Employee findEmployee(int empid){
		Employee temp = new Employee();
		temp.setId(empid);
		int index = employeesList.indexOf(temp);
		if(index!=-1) {
			return employeesList.get(index);
		}
		System.out.println("null returned");
		return null;
	}
	
	public static void printRecord(Employee e) {
		System.out.println("e got..."+e.getId());
		if(e!=null) {
			System.out.println(e.toString());
		}else System.out.println("No record");
		//todo
	}
	
//	all methods above it
	
	public static void main(String[] args) {
		int choice;
		
		while((choice = menuList())!=0) {
			try {
				switch (choice) {
				case 1:
					Employee[] arr = Program.getEmployees(); 
					Program.addEmployee(arr);
					break;
				case 2: 
					Program.acceptRecord(empid);
					Employee e = findEmployee(empid[0]);
					System.out.println("e..."+e.getId());
//					Program.printRecord(e);
//					System.out.println("..");
					break; 
//				case 3: 
//					Program.acceptRecord(empid);
//					boolean removedStatus = Program.removeEmployee(empid[0]); 
//					System.out.println(removedStatus ? "Employee removed" : "Employee not found");
//					break; 
//				case 4: 
//					Program.acceptRecord(empid);
//					Program.updateEmployee(empid[0]);
//					break; 
//				case 5: 
//					Program.printEmployees(); 
//					break; 
//				case 6: 
//					Program.writeRecord(path);
//					break; 
//				case 7: 
//					Program.readRecord(path);
//					Program.printEmployees();
//					break; 
				default:
					System.out.println("Invalid choice");
					break;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
	}
}
}
