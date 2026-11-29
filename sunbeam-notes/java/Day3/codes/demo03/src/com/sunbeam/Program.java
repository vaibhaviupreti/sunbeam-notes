package com.sunbeam;

import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		int[] arr1 = new int[3]; // default value 0 
		 
		int[] arr2 = new int[] {10,20,30}; 
		
		int[] arr3 = {10,20,30};
		
		/*
		for(int i = 0 ; i < arr3.length ; i++) {
			System.out.println(arr3[i]);
		}*/ 
		
		Scanner sc = new Scanner(System.in); 
		double[] arr4 = new double[3]; 
		System.out.println("Enter the elem : ");
		for(int i = 0 ; i < arr4.length ; i++) {
			arr4[i] = sc.nextDouble();  
		}
		double res = Program.arraySum(arr4); 
		System.out.println("Res : "+res);
		
	}
	public static double arraySum(double[] arr) {
		double res = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			res = res + arr[i]; 
		}
		return res; 
	}
}










