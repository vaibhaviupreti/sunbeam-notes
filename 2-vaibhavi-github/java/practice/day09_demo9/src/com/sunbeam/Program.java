package com.sunbeam;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import com.domain.Employee;
import com.utils.SortById;
import com.utils.SortByName;


//employee management system

public class Program {
	public static Scanner sc = new Scanner(System.in);
	
//	employee list will be added here later
	private static List<Employee> empList = new ArrayList<>(); //practice - this syntax	
	
// to find/update/delete an employee: user has to pass empid - saved as an array element.. why not a variable?
	public static int[] empid = new int [1]; //look: integer type array

//	menu to take user choice
	static int menulist() {
		System.out.println("-----Employee management system-----");
		System.out.println("0. Exit.");
		System.out.println("1. Add Employee.");
		System.out.println("2. Find Employee.");
		System.out.println("3. Update Employee.");
		System.out.println("4. Remove Employee.");
		System.out.println("5. Print Employees.");
		System.out.println("6. sorting..");
		return sc.nextInt();
	}
	
//	method: to help addEmployee() - has dummy array of employees
	public static Employee [] getInstanceOfEmployees(){
		Employee[] arr = new Employee[6]; // practice (add - new)
		arr[0] = new Employee(1, "Nilesh", 20000);
		arr[1] = new Employee(2, "Amruta", 20000);
		arr[2] = new Employee(3, "Shahrukh", 20000);
		arr[3] = new Employee(4, "Anita", 20000);
		arr[4] = new Employee(5, "Sangeeta", 20000);
		arr[5] = new Employee(6, "Chhaya", 20000);
		return arr;
	}
	
//	addEmployee(){....} //we have dummy array
	static void addEmployee(Employee[] employees){ //practice syntax
		for(Employee e: employees) {
			empList.add(e); //adding one by one
		}
		System.out.println("Added new employees..\n");
	}
	
// donot directly ask employee to enter empid for task - make function
	public static void acceptRecord(int[] empid){ //ref empid to array to add at [0]th
		System.out.print("enter employee ID: ");
		empid[0] = sc.nextInt();
		//todo
	}
	
	public static Employee findEmployee(int empid) { //why Employee type?
		Employee key = new Employee();
		key.setEmpid(empid); //init id
		int index = empList.indexOf(key); //index of uses .equals internally.. override
		if(index != -1) {
			System.out.println("hii");
			return empList.get(index); //get method will get info on passed index
		}
		return null;
	}
	
//	remove employee
	static void removeEmployee(int empid) {
		System.out.println("finding employee with id = " + empid);
		Employee emp =  new Employee();
		emp.setEmpid(empid);
		//finding.. and removing
		int index = empList.indexOf(emp);
		if(index != -1) {
			empList.remove(emp); //emp object 
			System.out.println("list updated.. removed employee with, id = " + empid);
		}	else {
			System.out.println("delete fail! emp not found");
		}
	}
	
//	update employee
	static void updateEmployee(int id) {
		//take id from param create object and set it
		Employee e = new Employee();
		e.setEmpid(id);
		//now we can compare objects and find index using array of objects method indexOf
		int index = empList.indexOf(e); //return index/-1
		if(index != -1) {
			//element found
			Employee employee = empList.get(index); //.get method to get original element from array and perform operation on orig not on copy
			employee.toString();
			System.out.println("choose 1. update name, 2. update salary");
//			switch case on user input 
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.print("Enter new name: ");
				sc.nextLine();
				String name_ = sc.nextLine();
				employee.setName(name_);
				break;
			}
			case 2: {
				System.out.println("Enter new Salary");
				double salary_ = sc.nextDouble();
				employee.setSalary(salary_);
				break;
			}
			default:
//				throw new IllegalArgumentException("Unexpected value: " + choice);
				System.out.println("IllegalArgumentException - Unexpected value");
			}
		}
		
	}
	
//	print employee
	public static void printEmployee(Employee e) { //getting one employee?
		if(e!=null)
			System.out.println(e.toString());
		else
			System.out.println("null value"); //always  null check this fn
		
	}
	
	public static void printEmployees() {
		System.out.println("printing..");
		System.out.println("size: " + empList.size());
		if(empList.size()>0) {
			for(Employee e: empList) {
				System.out.println(e.toString());
			}
			
		}
	}
	
	static int submenu(){
		System.out.println("0. Exit.");
		System.out.println("1. sort by ID.");
		System.out.println("2. sort by Name.");
		System.out.println("3. sort by Salary.");
		return sc.nextInt();		
	}
	
	public static void main(String[] args) {
//		choice variable to store users choice
		int choice;
//		loop to perform operation selected by the user
		while((choice = Program.menulist()) != 0) {
			switch(choice) {
				case 0: System.exit(0);
				break;
//				Add Employee. //create array (dummy employees)
				case 1: 
					Employee[] emp = Program.getInstanceOfEmployees(); //return ref of dummy array
					Program.addEmployee(emp); //dummy array passed to add new employees
					break;	
//				Find Employee
				case 2:
					acceptRecord(empid); //sending ref of array
					Employee e = findEmployee(empid[0]); //calling find function after taking value from user
					printEmployee(e);					
					break;
				//update an employee
				case 3:
					//get empid
					acceptRecord(empid);
					//sending to function 
					updateEmployee(empid[0]);
					break;
				//remove an employee
				case 4:
				//accept empid
				acceptRecord(empid); //sent blank
				removeEmployee(empid[0]);
				//remove it
										
					break;
				//print employees
				case 5:
					printEmployees();										
					break;
					
				//sorting
				case 6:
					//create comparator
					while((choice = submenu())!=0){
						//todo
						Comparator<Employee> comparator = null; 
						switch (choice) {
						case 0: System.exit(0);
						case 1: {
//							for(Employee empl :empList) {
							if (empList.size()<1) 
								System.out.println("nothong's to sort");
							else
								comparator = new SortById();
//							}
							break;}
						case 2: {
//							for(Employee empl :empList) {
								comparator = new SortByName();
//							}
							
							break;
						}
						default:
							System.out.println("default stmt..");
//							throw new IllegalArgumentException("Unexpected value: " + choice);
						}
					}
					break;

			}
			
		}
		
	}

}
