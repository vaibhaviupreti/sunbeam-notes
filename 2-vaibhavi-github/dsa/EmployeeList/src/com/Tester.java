package com;

import java.util.Scanner;

public class Tester {
	static Scanner sc = new Scanner(System.in);
	static EmpLinkedList emp_list = new EmpLinkedList();
	
	static int menuList(){		
		System.out.println("Make a choice:");
		System.out.println("1. Add an Employee.");
		System.out.println("2. Display all Employees.");
		System.out.println("3. Search Employee by name.");
		System.out.println("4. Delete Employee by empID.");
		System.out.println("5. Update salary of a Employee.");
		System.out.println("6. Sort Employee by Salary.");

		int choice = sc.nextInt();
		return choice;
		
	}
	
	public static void main(String[] args) {
		
		while(true)
		{
			int choice = menuList();
			System.out.println("User's choice: "+ choice);
			
			switch (choice) {
			case 1:{ //Add an employee
				System.out.println("Enter Employee ID");
				int eID = sc.nextInt(); sc.nextLine();
				
				System.out.println("Enter Employee Name");
				String eName = sc.nextLine();
				
				System.out.println("Enter Employee Salary");
				double eSalary = sc.nextDouble();
				
				Employee newEmp = new Employee(eID, eName, eSalary);
				emp_list.addEmpNode(newEmp);
				
				System.out.println("added..");
			}
			break;
			case 2:{
				//display all employees
				emp_list.display();
			}break;
			case 3:{
				//Search Employee by name
				Employee result = emp_list.searchByName("mahesh");
				if(result!=null) {
					System.out.println("Employee record: .. Name is: "+ result.getEmpName() + " and salary is: "+ result.getSalary());
				}else {
					System.out.println("result is null");
				}
			}break;
			case 4:{
				//Delete Employee by empID
				System.out.println("Which employee you want to delete ? Enter ID.. ");
				int id = sc.nextInt();
				emp_list.deleteById(id);
			}break;
			case 5:{
				//Update salary of a Employee
				System.out.println("enter id and salary you want to update: ");
				int ID = sc.nextInt();
				double sal= sc.nextDouble();
				Employee emp = emp_list.updateSalary(sal, ID);
				System.out.println("id and updated salary : "+ emp.getEmpID() + "and " + emp.getSalary());
			}break;
			case 6:{
				//Sort Employees by salary
			}break;
			default:
//				throw new IllegalArgumentException("Unexpected value: " + choice)
				System.out.println("Please enter correct choice");
				break;
			}
		}
	}
}
