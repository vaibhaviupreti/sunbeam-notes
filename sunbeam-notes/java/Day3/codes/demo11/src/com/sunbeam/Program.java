package com.sunbeam;
public class Program {
	public static void swap(int[] arr) {
		int temp = arr[0]; 
		arr[0] = arr[1]; 
		arr[1] = temp; 
	}
	public static void main(String[] args) {
		int[] a = {10 ,20}; 
		Program.swap(a);
		System.out.printf("a : %d b : %d",a[0],a[1]);

	}

}
/*
public class Program {
	public static void swap(int a , int b) {
		int temp = a; 
		a = b; 
		b = temp; 
	}
	public static void main(String[] args) {
		int a = 10 , b = 20; 
		Program.swap(a, b);
		System.out.printf("a : %d b : %d",a,b);

	}

}
*/ 





