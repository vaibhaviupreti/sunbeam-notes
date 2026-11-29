package com.sunbeam.tester;

import java.util.Scanner;
import com.sunbeam.entity.Patient;
import com.sunbeam.entity.DoublyLinkedList;

public class PatientManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DoublyLinkedList pendingList = new DoublyLinkedList();
        DoublyLinkedList servedList = new DoublyLinkedList();

        double totalCollection = 0;
        int choice;

        do {
            System.out.println("\n---------------------------");
            System.out.println("Patient Management System");
            System.out.println("---------------------------");
            System.out.println("1. Add Patient (Regular)");
            System.out.println("2. Add Critical Patient");
            System.out.println("3. Delete Patient by ID");
            System.out.println("4. Print Pending Patients");
            System.out.println("5. Serve Patient");
            System.out.println("6. Print Served Order");
            System.out.println("7. Print Today's Total Collection");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
            case 1: {
                Patient p = acceptPatient(sc);
                pendingList.addLast(p);
                System.out.println("Regular patient added.");
                break;
            }

            case 2: {
                Patient p = acceptPatient(sc);
                pendingList.addFirst(p);
                System.out.println("Critical patient added.");
                break;
            }

            case 3: {
                System.out.print("Enter patient ID to delete: ");
                int id = sc.nextInt();
                boolean deleted = pendingList.deleteById(id);
                System.out.println(deleted ? "Patient deleted." : "Patient not found.");
                break;
            }

            case 4:
                System.out.println("\nPending Patients:");
                pendingList.display();
                break;

            case 5: {   // Serve Patient Logic
                if (pendingList.isEmpty()) {
                    System.out.println("No patients to serve.");
                } else {
                    // Step 1: Remove from pending list
                    Patient served = pendingList.deleteFirst();

                    // Step 2: Add served patient to served list FIRST
                    servedList.addLast(served);

                    // Step 3: Accept bill amount
                    System.out.print("Enter bill amount: ");
                    double bill = sc.nextDouble();

                    // Step 4: Update patient bill
                    served.setBillAmount(bill);

                    // Step 5: Update total collection
                    totalCollection += bill;

                    System.out.println("Patient served: " + served);
                }
                break;
            }

            case 6:
                System.out.println("\nOrder of Patients Served:");
                servedList.display();
                break;

            case 7:
                System.out.println("Today's Total Collection: " + totalCollection);
                break;

            case 0:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }

    private static Patient acceptPatient(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Gender: ");
        String gender = sc.next();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Disease/Diagnosis: ");
        String disease = sc.next();

        return new Patient(id, name, gender, age, disease);
    }
}
