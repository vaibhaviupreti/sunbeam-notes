package com.sunbeam;

import java.util.Arrays;

public class Program {

	public static void main1(String[] args) {
		int[] arr = { 3 ,  1 , 2 , 12 , 9 }; 
		System.out.print("Before sorting : ");
		for(int e : arr) {
			System.out.print(e + " ");
		}
		System.out.println();
		System.out.print("After sorting : ");
		Arrays.sort(arr);
		for(int e : arr) {
			System.out.print(e + " ");
		}
	}
	public static void main2(String[] args) {
		Product[ ] arr = {
			new Product(3, "Pen", 11.33),
			new Product(4, "Pencil", 5.10),
			new Product(1, "Erasor", 6.66),
			new Product(5, "Sharpner", 7.33),
			new Product(2, "Book", 20.00)
	    }; 
		System.out.println("Before sorting : ");
		
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println(arr[i].toString());
		}
		Arrays.sort(arr);
		System.out.println("After sorting : ");
		
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println(arr[i].toString());
		}
	}
	public static void main3(String[] args) {
		Product2[ ] arr = {
				new Product2(3, "Pen", 11.33),
				new Product2(4, "Pencil", 5.10),
				new Product2(1, "Erasor", 6.66),
				new Product2(5, "Sharpner", 7.33),
				new Product2(2, "Book", 20.00)
		    }; 
			System.out.println("Before sorting : ");
			
			for(int i = 0 ; i < arr.length ; i++) {
				System.out.println(arr[i].toString());
			}
			Arrays.sort(arr);
			System.out.println("After sorting : ");
			
			for(int i = 0 ; i < arr.length ; i++) {
				System.out.println(arr[i].toString());
			}
	}
	public static void main(String[] args) {
		Product3[ ] arr = {
				new Product3(3, "Pen", 11.33),
				new Product3(4, "Pencil", 5.10),
				new Product3(1, "Erasor", 6.66),
				new Product3(5, "Sharpner", 7.33),
				new Product3(2, "Book", 20.00)
		    }; 
			System.out.println("Before sorting : ");
			
			for(int i = 0 ; i < arr.length ; i++) {
				System.out.println(arr[i].toString());
			}
			Arrays.sort(arr);
			System.out.println("After sorting : ");
			
			for(int i = 0 ; i < arr.length ; i++) {
				System.out.println(arr[i].toString());
			}
	}

}
