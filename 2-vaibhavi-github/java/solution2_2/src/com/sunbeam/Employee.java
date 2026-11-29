package com.sunbeam;

public class Employee {
    private String firstName;
    private String lastName;
    private double monthlySalary;

    // Constructor with validation for salary
    public Employee(String firstName, String lastName, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        if(monthlySalary > 0) {
            this.monthlySalary = monthlySalary;
        } else {
            this.monthlySalary = 0.0;
        }
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setMonthlySalary(double monthlySalary) {
        if(monthlySalary > 0) {
            this.monthlySalary = monthlySalary;
        }
    }

    // Calculate yearly salary
    public double calculateYearlySalary() {
        return monthlySalary * 12;
    }

    // Apply raise in percentage
    public void applyRaise(double percent) {
        monthlySalary += monthlySalary * percent / 100;
    }
}
