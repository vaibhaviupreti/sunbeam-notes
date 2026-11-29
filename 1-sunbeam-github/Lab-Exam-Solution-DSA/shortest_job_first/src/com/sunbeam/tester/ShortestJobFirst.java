package com.sunbeam.tester;

import java.util.ArrayList;
import java.util.Scanner;
import com.sunbeam.entity.*;
import com.sunbeam.entity.Process;

public class ShortestJobFirst {

    // SJF Scheduling - Using ONE ArrayList
    private static void scheduleSJF(DoublyCircularLinkedList list) {
        DoublyCircularLinkedList.Node head = list.getHead();
        if (head == null) {
            System.out.println("No processes to schedule.");
            return;
        }

        // Convert linked list to a single ArrayList
        ArrayList<Process> processes = new ArrayList<>();
        DoublyCircularLinkedList.Node temp = head;

        do {
            processes.add(temp.data);
            temp = temp.next;
        } while (temp != head);

        ArrayList<Process> execOrder = new ArrayList<>();

        int currentTime = 0;

        // Main SJF loop
        while (!processes.isEmpty()) {
            Process selected = null;

            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime) {
                    if (selected == null || p.getCpuBurst() < selected.getCpuBurst())
                        selected = p;
                }
            }

            if (selected == null) {
                currentTime++;
                continue;
            }

            selected.setWaitingTime(currentTime - selected.getArrivalTime());
            selected.setResponseTime(currentTime - selected.getArrivalTime());

            execOrder.add(selected);

            currentTime += selected.getCpuBurst();

            processes.remove(selected);
        }

        System.out.println("\n=== Execution Order ===");
        for (Process p : execOrder) {
            System.out.println(p);
        }
    }

    // Main Menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoublyCircularLinkedList list = new DoublyCircularLinkedList();
        int choice;

        while (true) {
            System.out.println("\n--- SJF Scheduling Menu ---");
            System.out.println("1. Add Process");
            System.out.println("2. Delete Process by ID");
            System.out.println("3. Display Processes");
            System.out.println("4. Schedule (SJF)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
            case 1:
                System.out.print("Enter PID: ");
                int pid = sc.nextInt();

                System.out.print("Enter Process Name: ");
                String name = sc.next();

                System.out.print("Enter Arrival Time: ");
                int at = sc.nextInt();

                System.out.print("Enter CPU Burst Time: ");
                int bt = sc.nextInt();

                list.addInSortedOrder(new Process(pid, name, at, bt));
                break;

            case 2:
                System.out.print("Enter PID to delete: ");
                int del = sc.nextInt();
                list.deleteById(del);
                break;

            case 3:
                list.display();
                break;

            case 4:
                scheduleSJF(list);
                break;

            case 0:
                System.out.println("Exiting...");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice!");
            }
        }
    }
}
