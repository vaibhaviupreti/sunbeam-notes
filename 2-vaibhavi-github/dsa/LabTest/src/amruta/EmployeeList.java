package amruta;

import java.util.Scanner;

public class EmployeeList {

    // Node structure
    static class Employee {
        int empId;
        String name;
        double salary;
        Employee next;

        Employee(int id, String name, double sal) {
            this.empId = id;
            this.name = name;
            this.salary = sal;
            this.next = null;
        }
    }

    static Employee head = null;
    static Scanner sc = new Scanner(System.in);

    // 1. Add Employee (at end)
    static void addEmployee() {
        System.out.print("Enter Emp ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        Employee newNode = new Employee(id, name, sal);

        if (head == null) {
            head = newNode;
        } else {
            Employee temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }
        System.out.println("Employee added successfully.");
    }

    // 2. Display Employees
    static void display() {
        if (head == null) {
            System.out.println("Employee list is empty.");
            return;
        }

        Employee temp = head;
        while (temp != null) {
            System.out.println(
                temp.empId + "  " + temp.name + "  " + temp.salary
            );
            temp = temp.next;
        }
    }

    // 3. Search by Name
    static void searchByName() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("Enter name to search: ");
        String key = sc.next();
        boolean found = false;

        Employee temp = head;
        while (temp != null) {
            if (temp.name.equalsIgnoreCase(key)) {
                System.out.println(
                    temp.empId + "  " + temp.name + "  " + temp.salary
                );
                found = true;
            }
            temp = temp.next;
        }

        if (!found)
            System.out.println("Employee not found.");
    }

    // 4. Delete by EmpID
    static void deleteById() {
        if (head == null) {
            System.out.println("No employee to delete.");
            return;
        }

        System.out.print("Enter Emp ID to delete: ");
        int id = sc.nextInt();

        // Case: first node
        if (head.empId == id) {
            head = head.next;
            System.out.println("Employee deleted.");
            return;
        }

        Employee prev = head;
        Employee curr = head.next;

        while (curr != null && curr.empId != id) {
            prev = curr;
            curr = curr.next;
        }

        if (curr == null) {
            System.out.println("Employee ID not found.");
        } else {
            prev.next = curr.next;
            System.out.println("Employee deleted.");
        }
    }

    // 5. Update Salary
    static void updateSalary() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("Enter Emp ID: ");
        int id = sc.nextInt();
        System.out.print("Enter new Salary: ");
        double sal = sc.nextDouble();

        Employee temp = head;
        while (temp != null) {
            if (temp.empId == id) {
                temp.salary = sal;
                System.out.println("Salary updated.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Employee not found.");
    }

    // 6. Sort by Salary
    static void sortBySalary() {
        if (head == null || head.next == null) {
            System.out.println("Sorting not required.");
            return;
        }

        for (Employee i = head; i.next != null; i = i.next) {
            for (Employee j = i.next; j != null; j = j.next) {
                if (i.salary > j.salary) {
                    // swap data
                    int id = i.empId;
                    String name = i.name;
                    double sal = i.salary;

                    i.empId = j.empId;
                    i.name = j.name;
                    i.salary = j.salary;

                    j.empId = id;
                    j.name = name;
                    j.salary = sal;
                }
            }
        }
        System.out.println("Employees sorted by salary.");
    }

    // Main Menu
    public static void main(String[] args) {
        int ch;
        do {
            System.out.println("\n1.Add 2.Display 3.Search 4.Delete 5.Update 6.Sort 0.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1: addEmployee(); break;
                case 2: display(); break;
                case 3: searchByName(); break;
                case 4: deleteById(); break;
                case 5: updateSalary(); break;
                case 6: sortBySalary(); break;
                case 0: System.out.println("Program terminated."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (ch != 0);
    }
}
