package com;

import java.util.Scanner; 

//binary search with recursion
public class BinarySearch {
	public static int count = 0;
	public static int recursiveBinarySearch(int[] arr,int left,int right,int key) {
		
//		if (key>arr[right]|| key<arr[left])
//			return -1;
		if(arr[left]>arr[right])
		{
			System.out.println("element is not available..");
			return -1;
		}
			else {
					int arrMid = (left+right)/2;
					count++;
					System.out.println("arrMid: "+ arr[arrMid]);
					if(key == arr[arrMid])
					{
						System.out.println("found at mid");
						return arr[arrMid];
					}
					if(key < arr[arrMid] )
						return recursiveBinarySearch(arr,left,arrMid-1,key);
					if(key > arr[arrMid] )
						return recursiveBinarySearch(arr,arrMid+1,right,key);					
			}

		return -1;
	}

	public static Scanner sc = new Scanner(System.in);
	public static void main(String args[]) {
		int [] arr = {10,20,25,30,40,50};
		int key = 30;
		int result = recursiveBinarySearch(arr,0,arr.length-1,key);
		
		System.out.println("result: "+ result);
		if(result!=-1)
			System.out.println("Element is found!"+" total recursion: "+count);
		else
			System.out.println("Element is not found!");
	}
}
