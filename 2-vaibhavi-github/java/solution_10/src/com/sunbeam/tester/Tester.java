package com.sunbeam.tester;

import java.util.Scanner;

import com.sunbeam.Employee;
import com.sunbeam.utils.FixedStack;
import com.sunbeam.utils.GrowableStack;
import com.sunbeam.utils.Stack;

public class Tester {
	private static Scanner sc = new Scanner(System.in);
    private static Stack stack = null; 
    
    private static void menuList() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Choose Fixed Stack");
        System.out.println("2. Choose Growable Stack");
        System.out.println("3. Push Employee");
        System.out.println("4. Pop Employee");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    private static void chooseFixedStack() {
        if (stack == null) {
            stack = new FixedStack();
            System.out.println("Fixed Stack chosen.");
        } else {
            System.out.println("Stack already chosen!");
        }
    }

    private static void chooseGrowableStack() {
        if (stack == null) {
            stack = new GrowableStack();
            System.out.println("Growable Stack chosen.");
        } else {
            System.out.println("Stack already chosen!");
        }
    }

    private static void pushEmp() {
        if (stack == null) {
            System.out.println("No stack chosen!");
        } else {
            System.out.print("Enter id: ");
            int id = sc.nextInt();
            System.out.print("Enter name: ");
            String name = sc.next();
            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            Employee e = new Employee(id, name, salary);
            stack.push(e);
        }
    }

    private static void popEmp() {
        if (stack == null) {
            System.out.println("No stack chosen!");
        } else {
            Employee popped = stack.pop();
            if (popped != null) {
                System.out.println("Popped: " + popped);
            }
        }
    }
    
		public static void main(String[] args) {
	        boolean exit = false;
	        while (!exit) {
	            menuList();
	            int choice = sc.nextInt();

	            switch (choice) {
	            case 1:
	            	chooseFixedStack();
	            	break;
	            
	            case 2:
	            	chooseGrowableStack();
	            	break;
	            	
	            case 3:
	            	pushEmp();
	            	break;
	            	
	            case 4:
	            	popEmp();
	            	break;
	            	
	            case 5:	
	                    exit = true;
	                    System.out.println("Exiting...");
	                    break;
	               
	            default:
	            	System.out.println("Invalid choice!");
	            }
	        }
	    }

}
