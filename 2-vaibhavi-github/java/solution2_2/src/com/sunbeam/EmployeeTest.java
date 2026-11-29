package com.sunbeam;

import java.util.Scanner;

public class EmployeeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Getting details for first employee
        System.out.println("Enter First employee details:");
        System.out.print("First Name: ");
        String fName1 = sc.nextLine();
        System.out.print("Last Name: ");
        String lName1 = sc.nextLine();
        System.out.print("Monthly Salary: ");
        double salary1 = sc.nextDouble();
        sc.nextLine(); // consume leftover newline

        // Getting details for second employee
        System.out.println("\nEnter Second employee details:");
        System.out.print("First Name: ");
        String fName2 = sc.nextLine();
        System.out.print("Last Name: ");
        String lName2 = sc.nextLine();
        System.out.print("Monthly Salary: ");
        double salary2 = sc.nextDouble();

        // Initializing employee objects..
        Employee emp1 = new Employee(fName1, lName1, salary1);
        Employee emp2 = new Employee(fName2, lName2, salary2);

        // Display: yearly salary
        System.out.println("\n--- Yearly Salary ---");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName() + ": " + emp1.calculateYearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName() + ": " + emp2.calculateYearlySalary());

        // Apply 10% raise
        emp1.applyRaise(10);
        emp2.applyRaise(10);

        // Display yearly salary after raise
        System.out.println("\n--- Yearly Salary after 10% raise ---");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName() + ": " + emp1.calculateYearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName() + ": " + emp2.calculateYearlySalary());
    }
}
