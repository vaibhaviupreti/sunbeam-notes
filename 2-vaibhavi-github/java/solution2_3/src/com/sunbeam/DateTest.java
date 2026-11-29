package com.sunbeam;

import java.util.Scanner;

public class DateTest {
	public static void main(String[] args) {
//		taking date values from user
		Scanner sc = new Scanner(System.in);
		System.out.println("official java date format: mm/dd/yyyy.");
		System.out.println("Enter month day, and year simultaneously (add spaces in between)..");
		int month = sc.nextInt();
		int day = sc.nextInt();
		int year = sc.nextInt();
		
//		creating new class "Date" object
		Date date = new Date(month,day,year);
		
		date.displayDate(); //official java date format: mm/dd/yyyy
		
		sc.close();
	}

}
