package com.sunbeam;

import java.util.Scanner;

public class CreditLimitChecker {
	static int menu(){ //why static is needed here?
		Scanner sc = new Scanner(System.in);
		System.out.println("<--Enter your choice-->");
		System.out.println("0. End program.");
		System.out.println("1. Create new customer.");
		System.out.println("2. Display new Balance.");
		System.out.println("3. Check credit score status.");
		int choice = sc.nextInt();
		return choice;
	}
	public static void main(String[] args) {
//		asking customer limit and created array
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter customer limit: ");
		int limit = sc.nextInt();		
		Customer arr[] = new Customer[limit]; //storage created.
		int count = 0;
//		filling customer details now and checking methods..
		while(true) {
			int choice = menu();
			
			switch(choice) {
//			Create new customer.
				case 1: {
					if(count>=limit) {
						System.out.println("limit reached..");
					}else {
						System.out.print("Enter account number: ");
						int accountNumber=sc.nextInt();
						System.out.print("Enter beginning balance: ");
						int beginningBalance=sc.nextInt();
						System.out.print("Enter total charges: ");
						int totalCharges=sc.nextInt();
						System.out.print("Enter total credits: ");
						int totalCredits=sc.nextInt();
						System.out.print("Enter credit limit: ");
						int creditLimit=sc.nextInt();
						Customer c1 = new Customer(accountNumber, beginningBalance,totalCharges, totalCredits, creditLimit);
						arr[count] = c1;
						count++;
						System.out.println("Customer Added successfully!");
					}
					break;
				}
//			Display new Balance.
				case 2: 
				{
					System.out.println("enter account number: ");
					int acNo = sc.nextInt();
					if(arr.length>0) {
						boolean flag = false;
						for(int i=0;i<count;i++) {
							if(arr[i]!= null && arr[i].getAccountNo()==acNo) { //arr[i]!= null && //redundant or required?
								flag =true;
								arr[i].calcNewBalance();
								arr[i].displayNewBalance();
							}
//							else {
//								System.out.println("Customer not found.");								
//							}
						}
						if(!flag) System.out.println("Customer not found.");
					}else {
						System.out.println("Oops! Customer list is empty.");
					}
					break;	
				}
//			Check credit score status.
				case 3: 
				{
					System.out.println("enter account number: ");
					int acNo = sc.nextInt();
					if(arr.length>0) {
						for(int i=0;i<count;i++) {
							if(arr[i]!= null && arr[i].getAccountNo()==acNo) { //arr[i]!= null && //redundant or required?
								arr[i].checkCreditLimitOverflow();
							}else {
								System.out.println("Customer not found.");								
							}
						}
					}else {
						System.out.println("Oops! Customer list is empty.");
					}
					break;	
				}
//			exit
				case 0: System.out.println("exiting.."); return;
			}
		}	
		}
	}
