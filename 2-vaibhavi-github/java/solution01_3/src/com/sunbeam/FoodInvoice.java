package com.sunbeam;
import java.util.Scanner;

public class FoodInvoice {
	 	static Scanner sc = new Scanner(System.in);
		static int menu() {
		 System.out.println("---- Food Menu ----");
         System.out.println("1. Dosa      - Rs. 50");
         System.out.println("2. Samosa    - Rs. 20");
         System.out.println("3. Idli      - Rs. 30");
         System.out.println("4. Poha      - Rs. 25");
         System.out.println("5. Sandwich  - Rs. 40");
//         more...options
         System.out.println("10. Generate Bill & Exit");
         System.out.print("Enter your choice: ");
         return sc.nextInt();
	}
	    public static void main(String[] args) {
	       double totalBill = 0;
	        boolean terminate = false;

	        while (!terminate) {
	           int choice = menu();
	            switch (choice) {
	                case 1:
	                    System.out.print("Enter quantity: ");
	                    int q1 = sc.nextInt();
	                    totalBill += q1 * 50;
	                    System.out.println(q1 + " Dosa(s) added.");
	                    break;
	                case 2:
	                    System.out.print("Enter quantity: ");
	                    int q2 = sc.nextInt();
	                    totalBill += q2 * 20;
	                    System.out.println(q2 + " Samosa(s) added.");
	                    break;
	                case 3:
	                    System.out.print("Enter quantity: ");
	                    int q3 = sc.nextInt();
	                    totalBill += q3 * 30;
	                    System.out.println(q3 + " Idli(s) added.");
	                    break;
	                case 4:
	                    System.out.print("Enter quantity: ");
	                    int q4 = sc.nextInt();
	                    totalBill += q4 * 25;
	                    System.out.println(q4 + " Poha(s) added.");
	                    break;
	                case 5:
	                    System.out.print("Enter quantity: ");
	                    int q5 = sc.nextInt();
	                    totalBill += q5 * 40;
	                    System.out.println(q5 + " Sandwich(es) added.");
	                    break;
	                case 10:
	                    System.out.println("\nTotal Bill = Rs. " + totalBill);
	                    System.out.println("Thank you! Visit again.");
	                    terminate = true;
	                    break;
	                default:
	                    System.out.println("Invalid choice. Try again.");
	            }
	        }
	        sc.close();
	    }
	}
