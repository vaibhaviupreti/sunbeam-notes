package com.sunbeam;

import java.util.Scanner;

public class Program {

	public static int divide(int num, int den){
		int res = num / den; // divide operator may throw ArithmeticException
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Enter numerator : ");
			int num = sc.nextInt();
			System.out.print("Enter denominator : ");
			int den = sc.nextInt();
			int result = divide(num, den);
			System.out.println("res : " + result);
		} catch (Throwable e) {
			System.out.println("Message : "+e.getMessage());
			//e.printStackTrace();
			//System.out.println("Divide by zero");
		}
	}

}
