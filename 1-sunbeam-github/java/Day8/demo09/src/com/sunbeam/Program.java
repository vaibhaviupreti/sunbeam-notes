package com.sunbeam;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

import com.domain.Employee;
import com.util.SortById;
import com.util.SortByName;
import com.util.SortBySalary;

public class Program {
	public static Employee[] getInstances( ) {
		Employee[] arr = new Employee[4]; 
		arr[0] = new Employee(3, "Rohan", 3000.00); 
		arr[1] = new Employee(2, "Ketan", 2000.00); 
		arr[2] = new Employee(1, "Pratik", 1000.00); 
		arr[3] = new Employee(4, "Omkar", 4000.00); 
		return arr; 
	}
	public static void print(Employee[] arr , Comparator<Employee> comparator) {
		Arrays.sort(arr,comparator); 
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println(arr[i].toString());
		}
	}
	public static int menuList( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("0.Exit");
		System.out.println("1.SortById");
		System.out.println("2.SortByName");
		System.out.println("3.SortBySalary");
		System.out.print("Enter the choice : ");
		return sc.nextInt(); 
	}
	public static void main(String[] args) {
		int choice; 
		Employee[] arr = Program.getInstances(); 
		while((choice = menuList())!=0) {
			Comparator<Employee> comparator = null; 
			switch (choice) {
			case 1:
				comparator = new SortById(); 
				break;
			case 2: 
				comparator = new SortByName(); 
				break; 
			case 3: 
				comparator = new SortBySalary(); 
				break; 
			default:
				System.out.println("Invalid choice : ");
				break;
			}
			Program.print(arr, comparator);
		}

	}

}
