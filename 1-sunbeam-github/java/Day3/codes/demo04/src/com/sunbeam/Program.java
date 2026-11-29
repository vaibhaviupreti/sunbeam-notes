package com.sunbeam;

import java.util.Scanner;

public class Program {
	public static void acceptRecord(int[] arr) {
		System.out.println("Enter eles : ");
		Scanner sc = new Scanner(System.in);
		for(int i = 0 ; i < arr.length ; i++) {
			arr[i] = sc.nextInt(); 
		}
	}
	public static void printRecord(int[] arr) {
		System.out.println("Array eles : ");
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println(arr[i]);
		}
	}
	public static void main(String[] args) {
		int[] arr = new int[3]; 
		Program.acceptRecord(arr);
		Program.printRecord(arr);
	}
	public static void main4(String[] args) {
		int[] arr = new int[3]; 
		System.out.println(arr[-1]);//java.lang.ArrayIndexOutOfBoundsException
	}
	public static void main3(String[] args) {
		int[] arr = new int[-3]; // java.lang.NegativeArraySizeException
	}
	public static void main2(String[] args) {
		int arr[]; // reference 
		arr = new int[3]; // instance 
		arr[0] = 10; 
		arr[1] = 20; 
		arr[2] = 30; 
		for(int ele : arr)
		  System.out.println(ele);
	}
	public static void main1(String[] args) {
		//int[] arr = null; // OK
		//int arr[] = null; // OK
	}
}










