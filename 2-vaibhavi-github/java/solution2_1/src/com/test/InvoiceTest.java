package com.test;

import java.util.Scanner;

import com.Invoice;

public class InvoiceTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		getting values for field init. from user
		System.out.println("Enter part number: ");
		String partNumber = sc.nextLine();

		System.out.println("Enter description: ");
		String description = sc.nextLine();

		System.out.println("Enter quantity: ");
		int quantity = sc.nextInt();

		System.out.println("Enter price per item: ");
		double pricePerItem = sc.nextDouble();
		
//		initializing invoice fields
		
//		manual init
//		Invoice i1 = new Invoice("D001","This is a screw.",20,15.63);
		
//		initializing through user values
		Invoice i1 = new Invoice(partNumber, description, quantity, pricePerItem);
		
//		calculating invoice amount - method calling
		double invoiceAmt = i1.calculateInvoiceAmount();
		
//		displaying all details together - calling getter function
		System.out.println(" ");
		System.out.println("----Hardware Item details----");
		System.out.println("Part Number: " + i1.getPartNumber());
		System.out.println("Description: " + i1.getDescription());
		System.out.println("Quantity of items: " + i1.getQuantity());
		System.out.println("price per item: " + i1.getPricePerItem());
		
		
//		displaying calculated amount on screen
		System.out.println("Calculated Invoice Amount: " +  " "+ i1.getQuantity()+ " * " + i1.getPricePerItem() + " = Rupees " +invoiceAmt + " only.");
	}

}
